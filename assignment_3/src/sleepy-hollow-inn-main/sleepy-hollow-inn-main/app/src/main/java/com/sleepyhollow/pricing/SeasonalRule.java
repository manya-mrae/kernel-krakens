package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public class SeasonalRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        return 0;
    }
}