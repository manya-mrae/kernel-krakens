package com.sleepyhollow.pricing;

import com.sleepyhollow.Booking;
import java.util.List;

public class PricingEngine {
    private List<PricingRule> rules;

    public PricingEngine(List<PricingRule> rules) {
        this.rules = rules;
    }

    public double calculate(Booking booking) {
        double price = 0.0;
                for (PricingRule rule : rules) {
            price = rule.apply(booking, price);
        }
        
        // rounds to 2 decimal
        return Math.round(price * 100.0) / 100.0;
    }
}