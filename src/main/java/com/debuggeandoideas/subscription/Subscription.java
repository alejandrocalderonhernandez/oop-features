package com.debuggeandoideas.subscription;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.java.Log;

@Data
@AllArgsConstructor
@Log
public abstract class Subscription {
    private String name;
    private Double price;
    private boolean hasAds;
    private String quality;
    private int screens;

    /*
     * implement in child classes
     */
    public abstract String getDescription();

    /*
    * Can't be modified
     */
    public Boolean payment() {
        log.info("Executing payment: " + this.price);
        return true;
    }

}
