package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public class BasePriceRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        return booking.getRoom().getBasePrice() * booking.getNumberOfNights();
    }
}