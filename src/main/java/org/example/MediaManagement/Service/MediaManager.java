package org.example.MediaManagement.Service;

import org.example.MediaManagement.Model.Processable;

public class MediaManager {
    public void processMedia(Processable media){
        if(media == null){
            throw new IllegalArgumentException("Invalid media");
        }
        media.process();
    }
}
