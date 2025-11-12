package com.debuggeandoideas.model;

public sealed interface MediaContent permits Movie, Series, Documentary {
    
    String getTitle();
    
    int getDuration();
    
    Rating getRating();
    
    String getDescription();
    
    boolean isAvailable();
}
