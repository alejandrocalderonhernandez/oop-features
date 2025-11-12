package com.debuggeandoideas;

import com.debuggeandoideas.model.*;
import com.debuggeandoideas.player.*;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;

@Log
public class Main {
    
    public static void main(String[] args) {
        
        List<MediaContent> catalog = new ArrayList<>();
        
        Movie movie = new Movie(
            "The Matrix",
            136,
            Rating.R,
            "A hacker discovers reality is a simulation",
            "Wachowski Brothers",
            1999
        );
        
        Series series = new Series(
            "Stranger Things",
            Rating.TV_14,
            "Kids battle supernatural forces in 1980s Indiana",
            4
        );
        
        series.addEpisode(new Episode(1, "Chapter One", 47, 1));
        series.addEpisode(new Episode(2, "Chapter Two", 55, 1));
        series.addEpisode(new Episode(3, "Chapter Three", 51, 1));
        
        Documentary documentary = new Documentary(
            "Planet Earth",
            50,
            Rating.TV_G,
            "Stunning exploration of Earth's natural wonders",
            "Nature",
            "David Attenborough"
        );
        
        catalog.add(movie);
        catalog.add(series);
        catalog.add(documentary);
        
        log.info("=== POLYMORPHISM DEMONSTRATION ===\n");
        
        for (MediaContent content : catalog) {
            log.info("Title: " + content.getTitle());
            log.info("Duration: " + content.getDuration() + " minutes");
            log.info("Rating: " + content.getRating());
            log.info("Available: " + content.isAvailable());
            log.info("---");
        }
        
        log.info("\n=== PLAYER DEMONSTRATION ===\n");
        
        MoviePlayer moviePlayer = new MoviePlayer(movie);
        log.info("Age restriction: " + moviePlayer.getRestrictionMessage());
        log.info("Can 15-year-old watch? " + moviePlayer.verifyAge(15));
        moviePlayer.play();
        moviePlayer.pause();
        moviePlayer.stop();
        
        log.info("\n");
        
        SeriesPlayer seriesPlayer = new SeriesPlayer(series);
        seriesPlayer.enableSubtitles("es");
        seriesPlayer.play();
        seriesPlayer.nextEpisode();
        seriesPlayer.download();
        log.info("Downloaded: " + seriesPlayer.isDownloaded());
        seriesPlayer.stop();
        
        log.info("\n");
        
        DocumentaryPlayer docPlayer = new DocumentaryPlayer(documentary);
        docPlayer.enableEducationalMode(true);
        docPlayer.play();
        docPlayer.addChapterMark();
        docPlayer.stop();
        
        log.info("\n=== ABSTRACTION DEMONSTRATION ===\n");
        
        List<Player> players = List.of(moviePlayer, seriesPlayer, docPlayer);
        
        for (Player player : players) {
            log.info("Playing content via " + player.getClass().getSimpleName());
            player.play();
            log.info("Is playing: " + player.isPlaying());
            player.stop();
            log.info("---");
        }
    }
}
