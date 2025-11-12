package com.debuggeandoideas.subscription;

/**
 * This interface should only allow the three specific subscription types SubscriptionWithAds.
 * Make it sealed to restrict its permitted implementations.
 */
public interface SubscriptionService {

     Subscription ExecutePayment(Subscription subscription);

}
