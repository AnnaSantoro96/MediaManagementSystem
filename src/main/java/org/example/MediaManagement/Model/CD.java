package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.Type;

public class CD extends Media implements Processable{

    public CD(String id, String artist, String title, String genre, int year) {
        super(id, artist, title, genre, year, Type.CD);
    }

    @Override
    public void process() {
        System.out.println("Processing CD");
    }
}
