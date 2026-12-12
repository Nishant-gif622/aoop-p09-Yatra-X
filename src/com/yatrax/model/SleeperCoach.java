package com.yatrax.model;

import com.yatrax.enums.BerthType;
import com.yatrax.enums.CoachClass;

public class SleeperCoach extends Coach {
    private static final long serialVersionUID = 1L;

    public SleeperCoach(String coachId, int totalBerths) {
        super(coachId, CoachClass.SL, totalBerths);
    }

    @Override
    protected void initializeBerths(int totalBerths) {
        BerthType[] pattern = {BerthType.LOWER, BerthType.MIDDLE, BerthType.UPPER};
        for (int i = 1; i <= totalBerths; i++) {
            berths.add(new Berth(i, pattern[(i - 1) % 3]));
        }
    }

    @Override
    public String getAmenities() {
        return "Non-AC, Fans, Charging Ports";
    }
}