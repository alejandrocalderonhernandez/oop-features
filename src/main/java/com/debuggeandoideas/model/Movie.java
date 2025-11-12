package com.debuggeandoideas.model;

public final class Movie implements MediaContent {
    
    private final String title;
    private final int durationInMinutes;
    private final Rating rating;
    private final String description;
    private final String director;
    private final int releaseYear;
    private boolean available;
    
    public Movie(String title, int durationInMinutes, Rating rating, 
                 String description, String director, int releaseYear) {
        this.title = title;
        this.durationInMinutes = durationInMinutes;
        this.rating = rating;
        this.description = description;
        this.director = director;
        this.releaseYear = releaseYear;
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
    
    public final String getDirector() {
        return director;
    }
    
    public final int getReleaseYear() {
        return releaseYear;
    }
    
    public final void setAvailable(boolean available) {
        this.available = available;
    }
    
    private String getGenreClassification() {
        return switch (rating) {
            case G, PG, TV_Y, TV_G -> "Family";
            case PG_13, TV_PG, TV_14 -> "Teen";
            case R, NC_17, TV_MA -> "Adult";
        };
    }
    
    protected String getFullInfo() {
        return String.format("%s (%d) - %s - %d min", 
            title, releaseYear, getGenreClassification(), durationInMinutes);
    }
}
