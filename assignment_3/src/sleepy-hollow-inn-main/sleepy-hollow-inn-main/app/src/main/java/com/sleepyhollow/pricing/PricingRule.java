package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;

public interface PricingRule {
    double apply(Booking booking, double currentPrice);
}