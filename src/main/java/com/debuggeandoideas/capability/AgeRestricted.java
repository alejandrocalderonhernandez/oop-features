package com.debuggeandoideas.capability;

import com.debuggeandoideas.model.Rating;

public interface AgeRestricted {
    
    boolean verifyAge(int userAge);
    
    int getMinimumAge();
    
    Rating getContentRating();
    
    String getRestrictionMessage();
}
