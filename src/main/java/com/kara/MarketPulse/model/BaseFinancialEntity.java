package com.kara.MarketPulse.model;

public abstract class BaseFinancialEntity implements FinancialEntity{
    /**
     * Different kinds of financial entities - called AssetClass
     */
    enum AssetClassType {
        Equity,
        Debt,
        CurrencyDerivatives,
        ManagedFunds
    }
    AssetClassType entityType;

}