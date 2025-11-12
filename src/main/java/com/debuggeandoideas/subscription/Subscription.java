package com.debuggeandoideas.subscription;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.java.Log;

@Data
@AllArgsConstructor
@Log
public abstract class Subscription {
    private String name;
    private boolean hasAds;
    private String quality;
    private int screens;

    public abstract String getDescription();

    public Boolean payment(double price) {
        log.info("Executing payment: " + price);
        return true;
    }

}
