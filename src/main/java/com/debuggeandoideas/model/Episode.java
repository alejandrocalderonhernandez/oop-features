package com.debuggeandoideas.model;

public final class Episode {
    
    private final int episodeNumber;
    private final String title;
    private final int durationInMinutes;
    private final int seasonNumber;
    
    public Episode(int episodeNumber, String title, int durationInMinutes, int seasonNumber) {
        this.episodeNumber = episodeNumber;
        this.title = title;
        this.durationInMinutes = durationInMinutes;
        this.seasonNumber = seasonNumber;
    }
    
    public final int getEpisodeNumber() {
        return episodeNumber;
    }
    
    public final String getTitle() {
        return title;
    }
    
    public final int getDurationInMinutes() {
        return durationInMinutes;
    }
    
    public final int getSeasonNumber() {
        return seasonNumber;
    }
}
