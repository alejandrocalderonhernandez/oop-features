package com.debuggeandoideas.subscription;

/**
 * This interface should only allow the service for build service security SubscriptionServiceImpl.class
 * Restrict its permitted implementations.
 */
public sealed interface SubscriptionService
        permits SubscriptionServiceImpl {

     String executePayment(Subscription subscription);

}
