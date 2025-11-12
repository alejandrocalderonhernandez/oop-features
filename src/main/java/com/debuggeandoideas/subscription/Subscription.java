package com.debuggeandoideas.subscription;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.java.Log;

@Data
@AllArgsConstructor
@Log
public abstract class Subscription {
    protected String name;
    protected Double price;
    protected boolean hasAds;
    protected String quality;
    protected int screens;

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
