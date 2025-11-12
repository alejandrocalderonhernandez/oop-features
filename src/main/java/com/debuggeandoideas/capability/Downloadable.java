package com.debuggeandoideas.capability;

public interface Downloadable {
    
    void download();
    
    void deleteDownload();
    
    boolean isDownloaded();
    
    long getDownloadSize();
}
