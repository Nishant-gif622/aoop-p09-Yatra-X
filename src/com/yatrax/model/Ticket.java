package com.yatrax.model;

import com.yatrax.enums.CoachClass;
import com.yatrax.enums.PaymentMethod;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String pnr;
    private final String trainNumber;
    private final String trainName;
    private final String fromStationCode;
    private final String toStationCode;
    private final int startSegmentIdx;
    private final int endSegmentIdx;
    private final CoachClass bookedClass;
    private final List<Passenger> passengers;
    private final double perPassengerFare;
    private final double totalFare;
    private final boolean tatkal;
    private final boolean optForAutoUpgrade;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime bookingTime;

    private Ticket(Builder builder) {
        this.pnr = builder.pnr;
        this.trainNumber = builder.trainNumber;
        this.trainName = builder.trainName;
        this.fromStationCode = builder.fromStationCode;
        this.toStationCode = builder.toStationCode;
        this.startSegmentIdx = builder.startSegmentIdx;
        this.endSegmentIdx = builder.endSegmentIdx;
        this.bookedClass = builder.bookedClass;
        this.passengers = new ArrayList<>(builder.passengers);
        this.perPassengerFare = builder.perPassengerFare;
        this.totalFare = builder.totalFare;
        this.tatkal = builder.tatkal;
        this.optForAutoUpgrade = builder.optForAutoUpgrade;
        this.paymentMethod = builder.paymentMethod;
        this.bookingTime = builder.bookingTime != null ? builder.bookingTime : LocalDateTime.now();
    }

    public String getPnr() { return pnr; }
    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getFromStationCode() { return fromStationCode; }
    public String getToStationCode() { return toStationCode; }
    public int getStartSegmentIdx() { return startSegmentIdx; }
    public int getEndSegmentIdx() { return endSegmentIdx; }
    public CoachClass getBookedClass() { return bookedClass; }
    public List<Passenger> getPassengers() { return Collections.unmodifiableList(passengers); }
    public double getPerPassengerFare() { return perPassengerFare; }
    public double getTotalFare() { return totalFare; }
    public boolean isTatkal() { return tatkal; }
    public boolean isOptForAutoUpgrade() { return optForAutoUpgrade; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getBookingTime() { return bookingTime; }

    public Passenger findPassengerById(String passengerId) {
        for (Passenger p : passengers) {
            if (p.getPassengerId().equalsIgnoreCase(passengerId)) {
                return p;
            }
        }
        return null;
    }

    public static class Builder {
        private String pnr;
        private String trainNumber;
        private String trainName;
        private String fromStationCode;
        private String toStationCode;
        private int startSegmentIdx;
        private int endSegmentIdx;
        private CoachClass bookedClass;
        private List<Passenger> passengers = new ArrayList<>();
        private double perPassengerFare;
        private double totalFare;
        private boolean tatkal;
        private boolean optForAutoUpgrade;
        private PaymentMethod paymentMethod;
        private LocalDateTime bookingTime;

        public Builder pnr(String pnr) { this.pnr = pnr; return this; }
        public Builder trainNumber(String trainNumber) { this.trainNumber = trainNumber; return this; }
        public Builder trainName(String trainName) { this.trainName = trainName; return this; }
        public Builder fromStationCode(String fromStationCode) { this.fromStationCode = fromStationCode; return this; }
        public Builder toStationCode(String toStationCode) { this.toStationCode = toStationCode; return this; }
        public Builder startSegmentIdx(int startSegmentIdx) { this.startSegmentIdx = startSegmentIdx; return this; }
        public Builder endSegmentIdx(int endSegmentIdx) { this.endSegmentIdx = endSegmentIdx; return this; }
        public Builder bookedClass(CoachClass bookedClass) { this.bookedClass = bookedClass; return this; }
        public Builder passengers(List<Passenger> passengers) { this.passengers = passengers; return this; }
        public Builder perPassengerFare(double perPassengerFare) { this.perPassengerFare = perPassengerFare; return this; }
        public Builder totalFare(double totalFare) { this.totalFare = totalFare; return this; }
        public Builder tatkal(boolean tatkal) { this.tatkal = tatkal; return this; }
        public Builder optForAutoUpgrade(boolean optForAutoUpgrade) { this.optForAutoUpgrade = optForAutoUpgrade; return this; }
        public Builder paymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public Builder bookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; return this; }

        public Ticket build() {
            return new Ticket(this);
        }
    }
}