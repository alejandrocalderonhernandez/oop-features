package com.debuggeandoideas.player;

import com.debuggeandoideas.model.MediaContent;
import lombok.extern.java.Log;

@Log
public abstract class Player {
    
    protected MediaContent content;
    protected boolean isPlaying;
    protected int currentPosition;
    
    protected Player(MediaContent content) {
        this.content = content;
        this.isPlaying = false;
        this.currentPosition = 0;
    }
    
    public final void play() {
        if (!content.isAvailable()) {
            log.info("Content is not available");
            return;
        }
        
        if (!isPlaying) {
            initialize();
            loadContent();
            startPlayback();
            isPlaying = true;
        }
    }
    
    public final void pause() {
        if (isPlaying) {
            pausePlayback();
            isPlaying = false;
        }
    }
    
    public final void stop() {
        if (isPlaying) {
            stopPlayback();
            cleanup();
            isPlaying = false;
            currentPosition = 0;
        }
    }
    
    public final boolean isPlaying() {
        return isPlaying;
    }
    
    public final int getCurrentPosition() {
        return currentPosition;
    }
    
    protected abstract void initialize();
    
    protected abstract void loadContent();
    
    protected abstract void startPlayback();
    
    protected abstract void pausePlayback();
    
    protected abstract void stopPlayback();
    
    protected abstract void cleanup();
    
    private void logPlaybackEvent(String event) {
        log.info(String.format("[%s] %s: %s", 
            getClass().getSimpleName(), event, content.getTitle()));
    }
    
    protected final void updatePosition(int position) {
        this.currentPosition = position;
    }
}
