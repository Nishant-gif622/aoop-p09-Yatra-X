package com.yatrax.model;

import com.yatrax.enums.CoachClass;

import java.io.Serializable;
import java.util.*;

public class Train implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String trainNumber;
    private final String trainName;
    private final List<Station> route;
    private final double baseFarePerKm;
    private final int racLimit;
    private final int waitlistLimit;

    private final Map<CoachClass, List<Coach>> coachesByClass = new EnumMap<>(CoachClass.class);
    // Stores "PNR:PassengerId" in FIFO order
    private final Map<CoachClass, Queue<String>> racQueues = new EnumMap<>(CoachClass.class);
    private final Map<CoachClass, Queue<String>> waitlistQueues = new EnumMap<>(CoachClass.class);

    public Train(String trainNumber, String trainName, List<Station> route,
                 double baseFarePerKm, int racLimit, int waitlistLimit) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.route = new ArrayList<>(route);
        this.baseFarePerKm = baseFarePerKm;
        this.racLimit = racLimit;
        this.waitlistLimit = waitlistLimit;

        for (CoachClass cc : CoachClass.values()) {
            coachesByClass.put(cc, new ArrayList<>());
            racQueues.put(cc, new LinkedList<>());
            waitlistQueues.put(cc, new LinkedList<>());
        }
    }

    public void addCoach(Coach coach) {
        coachesByClass.get(coach.getCoachClass()).add(coach);
    }

    public String getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public List<Station> getRoute() { return Collections.unmodifiableList(route); }
    public double getBaseFarePerKm() { return baseFarePerKm; }
    public int getRacLimit() { return racLimit; }
    public int getWaitlistLimit() { return waitlistLimit; }

    public List<Coach> getCoaches(CoachClass coachClass) {
        return coachesByClass.get(coachClass);
    }

    public List<Coach> getAllCoaches() {
        List<Coach> all = new ArrayList<>();
        for (List<Coach> list : coachesByClass.values()) {
            all.addAll(list);
        }
        return all;
    }

    public Queue<String> getRacQueue(CoachClass coachClass) {
        return racQueues.get(coachClass);
    }

    public Queue<String> getWaitlistQueue(CoachClass coachClass) {
        return waitlistQueues.get(coachClass);
    }

    public int getStationIndex(String stationCode) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).getCode().equalsIgnoreCase(stationCode)) {
                return i;
            }
        }
        return -1;
    }

    public int getDistanceKm(String fromCode, String toCode) {
        int start = getStationIndex(fromCode);
        int end = getStationIndex(toCode);
        if (start == -1 || end == -1 || start >= end) {
            return -1;
        }
        return route.get(end).getDistanceFromOriginKm() - route.get(start).getDistanceFromOriginKm();
    }

    public double calculatePerPassengerFare(String fromCode, String toCode, CoachClass coachClass, boolean tatkal) {
        int dist = getDistanceKm(fromCode, toCode);
        double fare = dist * baseFarePerKm * coachClass.getFareMultiplier();
        if (tatkal) {
            fare += coachClass.getTatkalSurge();
        }
        return Math.round(fare * 100.0) / 100.0;
    }

    public Coach findCoachById(String coachId) {
        for (Coach c : getAllCoaches()) {
            if (c.getCoachId().equalsIgnoreCase(coachId)) {
                return c;
            }
        }
        return null;
    }
}