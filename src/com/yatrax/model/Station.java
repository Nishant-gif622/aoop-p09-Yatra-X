package com.yatrax.model;

import java.io.Serializable;
import java.util.Objects;

public class Station implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String code;
    private final String name;
    private final int distanceFromOriginKm;

    public Station(String code, String name, int distanceFromOriginKm) {
        this.code = code.toUpperCase();
        this.name = name;
        this.distanceFromOriginKm = distanceFromOriginKm;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDistanceFromOriginKm() {
        return distanceFromOriginKm;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Station station)) return false;
        return code.equals(station.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}