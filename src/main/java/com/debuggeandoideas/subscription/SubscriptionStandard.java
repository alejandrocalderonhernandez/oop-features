package com.debuggeandoideas.subscription;

/*
 * Implement with yor preferred field
 */
public class SubscriptionStandard extends Subscription{

    public SubscriptionStandard() {
        super("Standard", 150.00, false, "2K", 2);
    }

    @Override
    public String getDescription() {
        return "This is a standard Subscription";
    }
}
