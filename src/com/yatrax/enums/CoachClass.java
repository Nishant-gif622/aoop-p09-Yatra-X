package com.yatrax.enums;

public enum CoachClass {
    SL("Sleeper", 1.0, 100.0),
    AC_3A("3-Tier AC", 2.2, 300.0),
    AC_2A("2-Tier AC", 3.4, 400.0);

    private final String displayName;
    private final double fareMultiplier;
    private final double tatkalSurge;

    CoachClass(String displayName, double fareMultiplier, double tatkalSurge) {
        this.displayName = displayName;
        this.fareMultiplier = fareMultiplier;
        this.tatkalSurge = tatkalSurge;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getFareMultiplier() {
        return fareMultiplier;
    }

    public double getTatkalSurge() {
        return tatkalSurge;
    }

    public CoachClass getNextHigherClass() {
        return switch (this) {
            case SL -> AC_3A;
            case AC_3A -> AC_2A;
            case AC_2A -> null;
        };
    }
}