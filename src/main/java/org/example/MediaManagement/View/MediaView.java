package org.example.MediaManagement.View;

import org.example.MediaManagement.Model.Media;

import java.util.List;

public class MediaView {
    public void printMedia(List<Media> mediaList){
        if (mediaList == null) {
            throw new IllegalArgumentException("Invalid mediaList");
        }

        if (mediaList.isEmpty()) {
            IO.println("No media available");
            return;
        }

        for (Media media : mediaList){
            IO.println(media);
        }
    }
}
