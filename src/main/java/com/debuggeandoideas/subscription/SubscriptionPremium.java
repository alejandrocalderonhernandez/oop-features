package com.debuggeandoideas.subscription;

/*
* Implement with yor preferred field
 */
public class SubscriptionPremium extends Subscription {

    public SubscriptionPremium() {
        super("Premium", 200.00, false, "4K", 4);
    }

    @Override
    public String getDescription() {
        return "This is a premium payment subscription";
    }
}
