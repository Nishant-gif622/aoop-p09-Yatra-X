package com.yatrax.model;

import com.yatrax.enums.BerthType;
import com.yatrax.enums.CoachClass;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class Coach implements Serializable {
    private static final long serialVersionUID = 1L;

    protected final String coachId;
    protected final CoachClass coachClass;
    protected final List<Berth> berths;

    // Fair FIFO lock per coach for thread-safe Tatkal bookings
    private transient ReentrantLock coachLock = new ReentrantLock(true);

    protected Coach(String coachId, CoachClass coachClass, int totalBerths) {
        this.coachId = coachId;
        this.coachClass = coachClass;
        this.berths = new ArrayList<>();
        initializeBerths(totalBerths);
    }

    protected abstract void initializeBerths(int totalBerths);

    public abstract String getAmenities();

    public String getCoachId() {
        return coachId;
    }

    public CoachClass getCoachClass() {
        return coachClass;
    }

    public List<Berth> getBerths() {
        return berths;
    }

    public ReentrantLock getLock() {
        if (coachLock == null) {
            coachLock = new ReentrantLock(true);
        }
        return coachLock;
    }

    public List<Berth> getAvailableBerths(int startIdx, int endIdx, String sessionId) {
        List<Berth> available = new ArrayList<>();
        for (Berth b : berths) {
            if (b.isAvailableForSegments(startIdx, endIdx, sessionId)) {
                available.add(b);
            }
        }
        return available;
    }

    public Berth getBerthByNumber(int berthNumber) {
        for (Berth b : berths) {
            if (b.getBerthNumber() == berthNumber) {
                return b;
            }
        }
        return null;
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.coachLock = new ReentrantLock(true);
    }
}