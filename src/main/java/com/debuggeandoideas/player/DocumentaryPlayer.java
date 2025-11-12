package com.debuggeandoideas.player;


import com.debuggeandoideas.model.Documentary;
import com.debuggeandoideas.model.MediaContent;
import lombok.extern.java.Log;

@Log
public final class DocumentaryPlayer extends Player {
    
    private final Documentary documentary;
    private boolean educationalMode;
    private int chapterMarks;
    
    public DocumentaryPlayer(MediaContent content) {
        super(content);
        this.documentary = (Documentary) content;
        this.educationalMode = false;
        this.chapterMarks = 0;
    }
    
    @Override
    protected void initialize() {
        log.info("Initializing documentary player for: " + documentary.getTitle());
        detectEducationalContent();
    }
    
    @Override
    protected void loadContent() {
        log.info("Loading documentary: " + documentary.getTitle());
        log.info("Topic: " + documentary.getTopic());
    }
    
    @Override
    protected void startPlayback() {
        log.info("Playing documentary: " + documentary.getTitle());
        if (educationalMode) {
            log.info("Educational mode enabled");
        }
    }
    
    @Override
    protected void pausePlayback() {
        log.info("Pausing documentary: " + documentary.getTitle());
    }
    
    @Override
    protected void stopPlayback() {
        log.info("Stopping documentary playback");
    }
    
    @Override
    protected void cleanup() {
        log.info("Cleaning up documentary player resources");
    }
    
    public final void enableEducationalMode(boolean enable) {
        this.educationalMode = enable;
        if (enable) {
            log.info("Educational features enabled");
        }
    }
    
    public final void addChapterMark() {
        chapterMarks++;
        log.info("Chapter mark added at position: " + getCurrentPosition());
    }
    
    public final int getChapterMarks() {
        return chapterMarks;
    }
    
    private void detectEducationalContent() {
        String topic = documentary.getTopic().toLowerCase();
        if (topic.contains("science") || topic.contains("history") || 
            topic.contains("nature") || topic.contains("education")) {
            educationalMode = true;
        }
    }
    
    protected String getNarratorInfo() {
        return "Narrated by: " + documentary.getNarrator();
    }
}
