package com.yatrax.model;

import com.yatrax.enums.BerthType;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Berth implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int berthNumber;
    private final BerthType berthType;

    // Segment index -> PNR (e.g., segment 0 = BZA->SC, segment 1 = SC->NDLS)
    private final Map<Integer, String> bookedSegments = new HashMap<>();

    // Temporary 30-sec lock tracking
    private String lockedBySessionId;
    private long lockExpiryMillis;

    public Berth(int berthNumber, BerthType berthType) {
        this.berthNumber = berthNumber;
        this.berthType = berthType;
    }

    public int getBerthNumber() {
        return berthNumber;
    }

    public BerthType getBerthType() {
        return berthType;
    }

    public boolean isLocked() {
        if (lockedBySessionId == null) return false;
        if (System.currentTimeMillis() > lockExpiryMillis) {
            releaseLock();
            return false;
        }
        return true;
    }

    public boolean lock(String sessionId, long durationMillis) {
        if (isLocked() && !sessionId.equals(lockedBySessionId)) {
            return false;
        }
        this.lockedBySessionId = sessionId;
        this.lockExpiryMillis = System.currentTimeMillis() + durationMillis;
        return true;
    }

    public void releaseLock() {
        this.lockedBySessionId = null;
        this.lockExpiryMillis = 0;
    }

    public boolean isAvailableForSegments(int startIdx, int endIdx, String sessionId) {
        if (isLocked() && !lockedBySessionId.equals(sessionId)) {
            return false;
        }
        for (int i = startIdx; i < endIdx; i++) {
            if (bookedSegments.containsKey(i)) {
                return false;
            }
        }
        return true;
    }

    public void bookSegments(int startIdx, int endIdx, String pnr) {
        for (int i = startIdx; i < endIdx; i++) {
            bookedSegments.put(i, pnr);
        }
        releaseLock();
    }

    public void freeSegments(int startIdx, int endIdx, String pnr) {
        for (int i = startIdx; i < endIdx; i++) {
            if (pnr.equals(bookedSegments.get(i))) {
                bookedSegments.remove(i);
            }
        }
    }

    public boolean isBookedAnySegment() {
        return !bookedSegments.isEmpty();
    }

    public Map<Integer, String> getBookedSegments() {
        return bookedSegments;
    }

    @Override
    public String toString() {
        return berthNumber + "-" + berthType.getShortCode();
    }
}