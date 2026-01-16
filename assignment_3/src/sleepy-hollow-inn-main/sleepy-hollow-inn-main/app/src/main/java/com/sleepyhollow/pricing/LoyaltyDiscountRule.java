package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public class LoyaltyDiscountRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        String level = booking.getGuest().getLoyaltyLevel();

        if (level == null) return currentPrice;

        if (level.equals("GOLD")) {
            return currentPrice * 0.90;
        } else if (level.equals("SILVER")) {
            return currentPrice * 0.95;
        }

        return currentPrice;
    }
}