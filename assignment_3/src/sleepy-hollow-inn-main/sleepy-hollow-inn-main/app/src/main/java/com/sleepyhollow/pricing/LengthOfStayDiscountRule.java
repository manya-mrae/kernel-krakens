package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public class LengthOfStayDiscountRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        long nights = booking.getNumberOfNights();

        // 14+ nights= -15%
        if (nights >= 14) {
            return currentPrice * 0.85;
        }
        
        // 7+ nights = -10%
        if (nights >= 7) {
            return currentPrice * 0.90;
        }

        return currentPrice;
    }
}