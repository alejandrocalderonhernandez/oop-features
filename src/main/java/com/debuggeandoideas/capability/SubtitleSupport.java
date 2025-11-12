package com.debuggeandoideas.capability;

import java.util.List;

public interface SubtitleSupport {
    
    void enableSubtitles(String language);
    
    void disableSubtitles();
    
    List<String> getAvailableSubtitles();
    
    String getCurrentSubtitleLanguage();
    
    boolean hasSubtitles();
}
