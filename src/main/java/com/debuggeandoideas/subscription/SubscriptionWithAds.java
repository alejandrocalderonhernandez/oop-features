package com.debuggeandoideas.subscription;

/*
 * Implement with yor preferred field
 */
public class SubscriptionWithAds extends Subscription {

    public SubscriptionWithAds() {
        super("Ads", 120.00, true, "2K", 2);
    }

    @Override
    public String getDescription() {
        return "This is a ads Subscription";
    }
}
