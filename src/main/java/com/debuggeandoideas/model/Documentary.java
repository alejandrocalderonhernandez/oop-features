package com.debuggeandoideas.model;

public final class Documentary implements MediaContent {
    
    private final String title;
    private final int durationInMinutes;
    private final Rating rating;
    private final String description;
    private final String topic;
    private final String narrator;
    private boolean available;
    
    public Documentary(String title, int durationInMinutes, Rating rating,
                       String description, String topic, String narrator) {
        this.title = title;
        this.durationInMinutes = durationInMinutes;
        this.rating = rating;
        this.description = description;
        this.topic = topic;
        this.narrator = narrator;
        this.available = true;
    }
    
    @Override
    public final String getTitle() {
        return title;
    }
    
    @Override
    public final int getDuration() {
        return durationInMinutes;
    }
    
    @Override
    public final Rating getRating() {
        return rating;
    }
    
    @Override
    public final String getDescription() {
        return description;
    }
    
    @Override
    public final boolean isAvailable() {
        return available;
    }
    
    public final String getTopic() {
        return topic;
    }
    
    public final String getNarrator() {
        return narrator;
    }
    
    public final void setAvailable(boolean available) {
        this.available = available;
    }
    
    private boolean isEducational() {
        return rating == Rating.G || rating == Rating.PG || rating == Rating.TV_G;
    }
    
    protected String getContentType() {
        return isEducational() ? "Educational Documentary" : "Documentary";
    }
}
