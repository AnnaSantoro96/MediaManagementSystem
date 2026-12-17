package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.Type;

import java.time.Year;

public abstract class Media {
    private final String id;
    private String artist;
    private String title;
    private String genre;
    private int year;
    private Type type;

    public Media(String id, String artist, String title, String genre, int year, Type type){
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid id");
        }
        this.id = id;
        setArtist(artist);
        setTitle(title);
        setGenre(genre);
        setYear(year);
        setType(type);
    }

    public String getId() {
        return id;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Invalid artist");
        }
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Invalid genre");
        }
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year < 1900 || year > Year.now().getValue()){
            throw new IllegalArgumentException("Invalid year");
        }
        this.year = year;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        if(type == null){
            throw new IllegalArgumentException("Invalid type");
        }
        this.type = type;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + "\nArtist: " + getArtist() + "\nTitle: " + getTitle() + "\nGenre: " + getGenre() + "\nYear: " + getYear() + "\nType: " + getType();
    }
}
