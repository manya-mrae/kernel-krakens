# Sleepy Hollow Inn PMS - Code Review and Refactoring Report
# Problem Identification

After reviewing the Sleepy Hollow Inn PMS code, we found a lot of design problems, especially in hotel class (also room):

### Problem 1: Terrible Pricing Calculations

Where: Hotel.calculatePrice(Booking booking)
Why:
The method calculates room price based on season, length of stay, and loyalty discounts all in one large function.
Contains plenty of if/else statements and hard-coded numbers (1.5, 0.8, 0.85 and so on).
Violates Open/Closed Principle because adding new pricing rules (e.g. weekend/weekday, last-minute discounts etc) requires editing this method.
Makes it difficult to test and maintain.

**Code Example:**
~~~
if (checkInMonth >= 6 && checkInMonth <= 8) {
    price = price * 1.5;
    if (nights >= 14) price = price * 0.85;
    else if (nights >= 7) price = price * 0.90;
}
~~~
### Problem 2: Hard-coded Cancellation Policies

Where: Hotel.cancelBooking(Booking booking) (based on room class)
Why:
The method uses string-based logic ("FLEXIBLE", "MODERATE", "STRICT") to determine refund amounts.
Nested conditions inside one method make it difficult to add new policies or allow guest choice.
Violates Single Responsibility Principle (SRP) - booking cancellation logic is tightly coupled to room type.

**Code Example:**
~~~
if (policy.equals("MODERATE")) {
    if (daysUntilCheckIn >= 7) refundAmount = booking.getTotalPrice();
    else if (daysUntilCheckIn >= 3) refundAmount = booking.getTotalPrice() * 0.5;
    else refundAmount = 0.0;
}
~~~

### Problem 3: Booking Lifecycle Uses Strings
Where: Hotel.confirmBooking, checkIn, checkOut, cancelBooking
Why:
The booking status is a string and each method has repeated if/else checks for valid transitions.
Violates Single Responsibility Principle and State design principles, making it hard to add new states or lifecycle rules.

**Code Example:**

~~~
if (booking.getStatus().equals("CONFIRMED")) {
    booking.setStatus("CHECKED_IN");
} else if (booking.getStatus().equals("PENDING")) {
    throw new IllegalStateException("Cannot check in - booking not confirmed");
}
~~~

### Problem 4: Notifications Hard-coded

Where:Hotel methods (confirmBooking, checkIn, checkOut)
Why:
Notifications for guests, housekeeping, front desk, and accounting are embedded in business logic.
Adding new notification channels (SMS, app notifications) or customizing guest preferences would require modifying core methods.
Violates Open/Closed Principle and Dependency Inversion Principle.

**Code example:**
~~~
if (booking.getStatus().equals("CHECKED_IN")) {
    booking.setStatus("CHECKED_OUT");
    
    sendEmailToGuest(booking.getGuest(), "Thank you for staying at Sleepy Hollow Inn!");
    notifyHousekeeping("Clean room " + booking.getRoom().getNumber());
    notifyFrontDesk("Guest " + booking.getGuest().getName() + " checked out");
    notifyAccounting("Final payment received for booking " + booking.getId());
~~~
# Prioritization Analysis

Chosen problem to refactor: **Pricing calculation**

Why:
Directly blocks adding features which might be requested by the client.
Refactoring this problem demonstrates how the system can be made extensible and maintainable.
Easy to isolate and test, showing clear improvement in flexibility.

Other issues we found, with their priorities:
Booking lifecycle - medium/high priority
Cancellation policies - medium priority
Notifications - medium priority

# Design Pattern Analysis

Selected Pattern: **Strategy Pattern**

Why:
Each pricing rule (season, loyalty, length-of-stay, future rules) can be encapsulated in a separate class.
PricingEngine applies all rules sequentially without modifying existing logic.
Respects Open/Closed Principle, making it easy to add new rules without touching existing code.

What we have:
Hard-coded if/else: Current method, not maintainable, violates OCP.

Alternative Patterns Considered:
Decorator Pattern: Could work for additive pricing, but more complex for conditional rules.
Trade-offs: Introduces more classes, but improves clarity, testability, and extensibility.

# Refactoring Summary
**Before Refactoring:**
One large method with nested if/else
Hard-coded rules, not extensible

**After Refactoring:**
Created PricingRule interface
Implemented concrete rules: BasePriceRule, SeasonalRule, LengthOfStayDiscountRule, LoyaltyDiscountRule
Added PricingEngine to combine rules

**Code Example After Refactor:**
~~~
List<PricingRule> rules = List.of(
    new BasePriceRule(),
    new SeasonalRule(),
    new LengthOfStayDiscountRule(),
    new LoyaltyDiscountRule()
);
PricingEngine engine = new PricingEngine(rules);
double price = engine.calculate(booking);
booking.setTotalPrice(price);
~~~

### Impact:
Adding new rules (examples - weekend/weekday, last-minute) only requires adding a new PricingRule class.
Easier to test each pricing rule independently.
Booking creation code remains simple and readable.


# Refactoring Roadmap
| Remaining Problem        | Suggested Pattern | Complexity    |
|--------------------------|-----------------|---------------|
| Cancellation policies    | Strategy / Policy | Medium       |
| Booking lifecycle        | State            | Medium/High  |
| Notifications            | Observer / Event | Medium       |
| Room availability checks | Repository       | Medium       |
| Guest loyalty tracking   | Strategy         | Easy         |


### Recommended Order:
1. Cancellation policies
2. Booking lifecycle
3. Notifications
4. Room availability

**Notes:**
Fixing cancellation policies next will also reduce complexity in Hotel.cancelBooking.
Applying State pattern to booking lifecycle will simplify future feature additions (examples - no-show, group check-in).
Observer pattern for notifications decouples communication from business logic.

# Lessons Learned
We will avoid monolithic methods with multiple responsibilities.
We will rarely use string constants for status or types sparingly; dedicated classes are safer and better.
We will encapsulate business rules in separate classes to improve testability and maintainability.
Lastly, we will respect Open/Closed Principle to make future feature additions easier.


