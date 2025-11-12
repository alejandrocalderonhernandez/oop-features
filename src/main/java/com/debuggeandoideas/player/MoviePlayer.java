package com.debuggeandoideas.player;


import com.debuggeandoideas.capability.AgeRestricted;
import com.debuggeandoideas.model.MediaContent;
import com.debuggeandoideas.model.Movie;
import com.debuggeandoideas.model.Rating;
import lombok.extern.java.Log;

@Log
public final class MoviePlayer extends Player implements AgeRestricted {
    
    private final Movie movie;
    private int bufferSize;
    private boolean hdEnabled;
    
    public MoviePlayer(MediaContent content) {
        super(content);
        this.movie = (Movie) content;
        this.bufferSize = 1024;
        this.hdEnabled = true;
    }
    
    @Override
    protected void initialize() {
        log.info("Initializing movie player for: " + movie.getTitle());
        configureVideoSettings();
    }
    
    @Override
    protected void loadContent() {
        log.info("Loading movie: " + movie.getTitle());
        allocateBuffer();
    }
    
    @Override
    protected void startPlayback() {
        log.info("Starting movie playback: " + movie.getTitle());
        enableHDIfAvailable();
    }
    
    @Override
    protected void pausePlayback() {
        log.info("Pausing movie: " + movie.getTitle());
    }
    
    @Override
    protected void stopPlayback() {
        log.info("Stopping movie: " + movie.getTitle());
    }
    
    @Override
    protected void cleanup() {
        log.info("Cleaning up movie player resources");
        releaseBuffer();
    }
    
    @Override
    public boolean verifyAge(int userAge) {
        return userAge >= getMinimumAge();
    }
    
    @Override
    public int getMinimumAge() {
        return switch (movie.getRating()) {
            case G, TV_Y, TV_G -> 0;
            case PG, TV_PG -> 7;
            case PG_13, TV_14 -> 13;
            case R, TV_MA -> 17;
            case NC_17 -> 18;
        };
    }
    
    @Override
    public Rating getContentRating() {
        return movie.getRating();
    }
    
    @Override
    public String getRestrictionMessage() {
        return String.format("This movie is rated %s. Minimum age: %d", 
            movie.getRating(), getMinimumAge());
    }
    
    public final void enableHD(boolean enable) {
        this.hdEnabled = enable;
    }
    
    private void configureVideoSettings() {
        log.info("Configuring video settings");
    }
    
    private void allocateBuffer() {
        log.info("Allocating buffer: " + bufferSize + " KB");
    }
    
    private void releaseBuffer() {
        log.info("Releasing buffer");
    }
    
    private void enableHDIfAvailable() {
        if (hdEnabled) {
            log.info("HD playback enabled");
        }
    }
}
