package com.yatrax.model;

import com.yatrax.enums.BerthType;
import com.yatrax.enums.CoachClass;

public class SecondACCoach extends Coach {
    private static final long serialVersionUID = 1L;

    public SecondACCoach(String coachId, int totalBerths) {
        super(coachId, CoachClass.AC_2A, totalBerths);
    }

    @Override
    protected void initializeBerths(int totalBerths) {
        // 2A has only Lower and Upper berths (no Middle)
        BerthType[] pattern = {BerthType.LOWER, BerthType.UPPER};
        for (int i = 1; i <= totalBerths; i++) {
            berths.add(new Berth(i, pattern[(i - 1) % 2]));
        }
    }

    @Override
    public String getAmenities() {
        return "AC, Privacy Curtains, Premium Bedding, Spacious Berths";
    }
}