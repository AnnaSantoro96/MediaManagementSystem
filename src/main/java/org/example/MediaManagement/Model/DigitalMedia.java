package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.Type;

public class DigitalMedia extends Media {

    public DigitalMedia(String id, String artist, String title,
                        String genre, int year) {
        super(id, artist, title, genre, year, Type.DIGITAL);
    }

}

