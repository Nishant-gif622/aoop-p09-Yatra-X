package com.yatrax.enums;

public enum BerthType {
    LOWER("LB"),
    MIDDLE("MB"),
    UPPER("UB");

    private final String shortCode;

    BerthType(String shortCode) {
        this.shortCode = shortCode;
    }

    public String getShortCode() {
        return shortCode;
    }
}