package org.example.MediaManagement.View;

import org.example.MediaManagement.Model.Media;

import java.util.List;

public class MediaView {
        private final OutputWriter output;

        public MediaView(OutputWriter output) {
            if(output == null){
                throw new IllegalArgumentException("Invalid input");
            }
            this.output = output;
        }


    public void printMedia(List<Media> mediaList){
        if (mediaList == null) {
            throw new IllegalArgumentException("Invalid mediaList");
        }

        if (mediaList.isEmpty()) {
            output.print("No media available");
            return;
        }

        for (Media media : mediaList){
            output.print(media.toString());
        }
    }
}
