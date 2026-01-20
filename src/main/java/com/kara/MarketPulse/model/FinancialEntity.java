package com.kara.MarketPulse.model;

import java.io.Serializable;

public interface FinancialEntity extends Serializable {

    enum PeriodType{
        ytd,
        threeMonth,
        sixMonth,
        monthly,
        annual,
        threeYears,
        fiveYears
    }

    public FinancialEntity entityType();

    public int pastPerformance(PeriodType periodType);

    public int currentValue();
}
