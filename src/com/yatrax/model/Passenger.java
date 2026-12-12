package com.yatrax.model;

import com.yatrax.enums.BerthType;
import com.yatrax.enums.BookingStatus;
import com.yatrax.enums.CoachClass;

import java.io.Serializable;

public class Passenger implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String passengerId;
    private final String name;
    private final int age;
    private final String gender;
    private final BerthType berthPreference;

    private BookingStatus status;
    private CoachClass allocatedClass;
    private String coachId;
    private int berthNumber; // -1 if RAC/WL/Cancelled
    private int queuePosition; // RAC-1, WL-2 etc.

    public Passenger(String passengerId, String name, int age, String gender, BerthType berthPreference) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.berthPreference = berthPreference;
        this.berthNumber = -1;
        this.queuePosition = 0;
    }

    public String getPassengerId() { return passengerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public BerthType getBerthPreference() { return berthPreference; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    public CoachClass getAllocatedClass() { return allocatedClass; }
    public void setAllocatedClass(CoachClass allocatedClass) { this.allocatedClass = allocatedClass; }

    public String getCoachId() { return coachId; }
    public void setCoachId(String coachId) { this.coachId = coachId; }

    public int getBerthNumber() { return berthNumber; }
    public void setBerthNumber(int berthNumber) { this.berthNumber = berthNumber; }

    public int getQueuePosition() { return queuePosition; }
    public void setQueuePosition(int queuePosition) { this.queuePosition = queuePosition; }

    public String getSeatSummary() {
        if (status == BookingStatus.CONFIRMED) {
            return status.getColoredLabel() + " (" + coachId + ", Berth " + berthNumber + ")";
        } else if (status == BookingStatus.RAC || status == BookingStatus.WAITLIST) {
            return status.getColoredLabel() + "-" + queuePosition;
        }
        return status != null ? status.getColoredLabel() : "PENDING";
    }
}