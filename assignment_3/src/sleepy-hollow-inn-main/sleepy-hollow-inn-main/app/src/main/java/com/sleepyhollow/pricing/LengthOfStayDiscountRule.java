package com.sleepyhollow.pricing;
import com.sleepyhollow.Booking;

public class LengthOfStayDiscountRule implements PricingRule {
    @Override
    public double apply(Booking booking, double currentPrice) {
        return 0;
    }
}