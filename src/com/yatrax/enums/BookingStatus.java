package com.yatrax.enums;

public enum BookingStatus {
    CONFIRMED("CNF", "\u001B[32m"),   // Green
    RAC("RAC", "\u001B[33m"),         // Yellow
    WAITLIST("WL", "\u001B[31m"),     // Red
    LOCKED("LCK", "\u001B[36m"),      // Cyan (30-sec payment lock)
    CANCELLED("CAN", "\u001B[90m");   // Gray

    private final String code;
    private final String ansiColor;
    private static final String RESET = "\u001B[0m";

    BookingStatus(String code, String ansiColor) {
        this.code = code;
        this.ansiColor = ansiColor;
    }

    public String getCode() {
        return code;
    }

    public String getColoredLabel() {
        return ansiColor + this.name() + RESET;
    }
}