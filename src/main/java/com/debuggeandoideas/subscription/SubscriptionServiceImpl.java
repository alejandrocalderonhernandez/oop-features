package com.debuggeandoideas.subscription;

public non-sealed class SubscriptionServiceImpl implements SubscriptionService {

    @Override
    public String executePayment(Subscription subscription) {
        return switch (subscription) {
            case SubscriptionStandard s -> "STANDARD";
            case SubscriptionPremium p -> "PREMIUM";
            case SubscriptionWithAds a -> "WITH_ADS";
            case null -> "NULL_SUBSCRIPTION";
            default -> "UNKNOWN";
        };
    }
}
