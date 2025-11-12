package com.debuggeandoideas.player;

import com.debuggeandoideas.capability.Downloadable;
import com.debuggeandoideas.capability.SubtitleSupport;
import com.debuggeandoideas.model.Episode;
import com.debuggeandoideas.model.MediaContent;
import com.debuggeandoideas.model.Series;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
public final class SeriesPlayer extends Player implements SubtitleSupport, Downloadable {
    
    private final Series series;
    private Episode currentEpisode;
    private int currentEpisodeIndex;
    private String currentSubtitleLanguage;
    private final List<String> availableSubtitles;
    private boolean subtitlesEnabled;
    private boolean downloaded;
    private long downloadSize;
    
    public SeriesPlayer(MediaContent content) {
        super(content);
        this.series = (Series) content;
        this.currentEpisodeIndex = 0;
        this.availableSubtitles = new ArrayList<>(List.of("en", "es", "fr", "de", "pt"));
        this.subtitlesEnabled = false;
        this.downloaded = false;
        this.downloadSize = 0L;
        
        if (!series.getEpisodes().isEmpty()) {
            this.currentEpisode = series.getEpisodes().get(0);
        }
    }
    
    @Override
    protected void initialize() {
        log.info("Initializing series player for: " + series.getTitle());
        loadEpisodeList();
    }
    
    @Override
    protected void loadContent() {
        if (currentEpisode != null) {
            log.info("Loading episode: " + currentEpisode.getTitle());
        }
    }
    
    @Override
    protected void startPlayback() {
        if (currentEpisode != null) {
            log.info("Playing: " + currentEpisode.getTitle());
            if (subtitlesEnabled) {
                log.info("Subtitles: " + currentSubtitleLanguage);
            }
        }
    }
    
    @Override
    protected void pausePlayback() {
        log.info("Pausing episode: " + 
            (currentEpisode != null ? currentEpisode.getTitle() : "Unknown"));
    }
    
    @Override
    protected void stopPlayback() {
        log.info("Stopping series playback");
    }
    
    @Override
    protected void cleanup() {
        log.info("Cleaning up series player resources");
    }
    
    @Override
    public void enableSubtitles(String language) {
        if (availableSubtitles.contains(language)) {
            this.currentSubtitleLanguage = language;
            this.subtitlesEnabled = true;
            log.info("Subtitles enabled: " + language);
        }
    }
    
    @Override
    public void disableSubtitles() {
        this.subtitlesEnabled = false;
        log.info("Subtitles disabled");
    }
    
    @Override
    public List<String> getAvailableSubtitles() {
        return new ArrayList<>(availableSubtitles);
    }
    
    @Override
    public String getCurrentSubtitleLanguage() {
        return currentSubtitleLanguage;
    }
    
    @Override
    public boolean hasSubtitles() {
        return !availableSubtitles.isEmpty();
    }
    
    @Override
    public void download() {
        if (!downloaded) {
            log.info("Downloading series: " + series.getTitle());
            this.downloadSize = calculateDownloadSize();
            this.downloaded = true;
            log.info("Download complete. Size: " + downloadSize + " MB");
        }
    }
    
    @Override
    public void deleteDownload() {
        if (downloaded) {
            log.info("Deleting download: " + series.getTitle());
            this.downloaded = false;
            this.downloadSize = 0L;
        }
    }
    
    @Override
    public boolean isDownloaded() {
        return downloaded;
    }
    
    @Override
    public long getDownloadSize() {
        return downloadSize;
    }
    
    public final void nextEpisode() {
        List<Episode> episodes = series.getEpisodes();
        if (currentEpisodeIndex < episodes.size() - 1) {
            currentEpisodeIndex++;
            currentEpisode = episodes.get(currentEpisodeIndex);
            log.info("Next episode: " + currentEpisode.getTitle());
        }
    }
    
    public final void previousEpisode() {
        if (currentEpisodeIndex > 0) {
            currentEpisodeIndex--;
            currentEpisode = series.getEpisodes().get(currentEpisodeIndex);
            log.info("Previous episode: " + currentEpisode.getTitle());
        }
    }
    
    public final Episode getCurrentEpisode() {
        return currentEpisode;
    }
    
    private void loadEpisodeList() {
        log.info("Loading " + series.getTotalEpisodes() + " episodes");
    }
    
    private long calculateDownloadSize() {
        return series.getTotalEpisodes() * 500L;
    }
}
