package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public class SeasonalRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        int month = booking.getCheckInDate().getMonthValue();

        if (month >= 6 && month <= 8) {
            return currentPrice * 1.5;
        }
        
        if (month >= 11 || month <= 2) {
            return currentPrice * 0.8;
        }
        return currentPrice;
    }
}