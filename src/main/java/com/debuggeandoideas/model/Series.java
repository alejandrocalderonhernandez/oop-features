package com.debuggeandoideas.model;

import java.util.ArrayList;
import java.util.List;

public final class Series implements MediaContent {
    
    private final String title;
    private final Rating rating;
    private final String description;
    private final List<Episode> episodes;
    private final int numberOfSeasons;
    private boolean available;
    
    public Series(String title, Rating rating, String description, int numberOfSeasons) {
        this.title = title;
        this.rating = rating;
        this.description = description;
        this.numberOfSeasons = numberOfSeasons;
        this.episodes = new ArrayList<>();
        this.available = true;
    }
    
    @Override
    public final String getTitle() {
        return title;
    }
    
    @Override
    public final int getDuration() {
        return calculateTotalDuration();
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
    
    public final void addEpisode(Episode episode) {
        episodes.add(episode);
    }
    
    public final List<Episode> getEpisodes() {
        return new ArrayList<>(episodes);
    }
    
    public final int getNumberOfSeasons() {
        return numberOfSeasons;
    }
    
    public final int getTotalEpisodes() {
        return episodes.size();
    }
    
    public final void setAvailable(boolean available) {
        this.available = available;
    }
    
    private int calculateTotalDuration() {
        return episodes.stream()
            .mapToInt(Episode::getDurationInMinutes)
            .sum();
    }
    
    protected List<Episode> getEpisodesBySeason(int seasonNumber) {
        return episodes.stream()
            .filter(ep -> ep.getSeasonNumber() == seasonNumber)
            .toList();
    }
}
