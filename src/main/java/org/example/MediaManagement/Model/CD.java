package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.Type;

public class CD extends Media {

    public CD(String id, String artist, String title, String genre, int year){
        super(id, artist, title, genre, year, Type.CD);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
