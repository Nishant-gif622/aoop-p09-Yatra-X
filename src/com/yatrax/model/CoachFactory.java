package com.yatrax.model;

import com.yatrax.enums.CoachClass;

public class CoachFactory {

    private CoachFactory() {
    }

    public static Coach createCoach(CoachClass coachClass, String coachId, int totalBerths) {
        return switch (coachClass) {
            case SL -> new SleeperCoach(coachId, totalBerths);
            case AC_3A -> new ThirdACCoach(coachId, totalBerths);
            case AC_2A -> new SecondACCoach(coachId, totalBerths);
        };
    }
}