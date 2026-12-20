package org.example.MediaManagement.Service;

import org.example.MediaManagement.Exception.MediaAlreadyExsistsException;
import org.example.MediaManagement.Exception.NoMediaAvailabelException;
import org.example.MediaManagement.Model.Media;

import java.time.Year;
import java.util.*;

public class Store {
   private final Map<String, Media> medias;

    public Store(){
        medias = new HashMap<>();
    }

    public void addMedia(Media media) throws MediaAlreadyExsistsException {
        if(media == null){
            throw new IllegalArgumentException("Invalid media");
        }

        if(medias.containsKey(media.getId())){
            throw new MediaAlreadyExsistsException("The media is already present");
        }

        medias.put(media.getId(), media);
    }


    public void removeMedia(String id) throws NoMediaAvailabelException {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invaid id");
        }

        if(!medias.containsKey(id)){
            throw new NoMediaAvailabelException("The media is not present");
        }

        medias.remove(id);
    }


    public Media findMediaById(String id) throws NoMediaAvailabelException {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid id");
        }

        Media media = medias.get(id);

        if(media == null){
            throw new NoMediaAvailabelException("The media is not present");
        }
        return media;
    }

    public List<Media> findAllMediaByTitle(String title){
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }

        List<Media> titles = new ArrayList<>();

        for (Media media : medias.values()){
            if(media.getTitle().equalsIgnoreCase(title)){
                titles.add(media);
            }
        }
        return titles;
    }

    public List<Media> findAllMediaByArtist(String artist){
        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Invalid artist");
        }

        List<Media> artists = new ArrayList<>();

        for(Media media : medias.values()){
            if(media.getArtist().equalsIgnoreCase(artist)){
                artists.add(media);
            }
        }
        return artists;
    }

    public List<Media> findAllMediaByGenre(String genre){
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Invalid genre");
        }

        List<Media> genres = new ArrayList<>();
        for (Media media : medias.values()){
            if(media.getGenre().equalsIgnoreCase(genre)){
                genres.add(media);
            }
        }
        return genres;
    }

    public List<Media> getAllMedia() throws NoMediaAvailabelException {
        if (medias.isEmpty()) {
            throw new NoMediaAvailabelException("No media available");
        }

        return new ArrayList<>(medias.values());
    }


    public List<Media> findAllMediaByYear(int year){
        if(year < 1900 || year > Year.now().getValue()){
            throw new IllegalArgumentException("Invalid year");
        }

        List<Media> mediaList = new ArrayList<>();
        for(Media media : medias.values()){
            if(media.getYear() == year){
                mediaList.add(media);
            }
        }
        return mediaList;
    }

    public void updateMedia(String id, String artist, String title, String genre, int year) throws NoMediaAvailabelException {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid id");
        }

        if(artist == null || artist.isBlank()){
            throw new IllegalArgumentException("Invalid artist");
        }

        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Invalid title");
        }

        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Invalid genre");
        }

        if(year < 1900 || year > Year.now().getValue()){
            throw new IllegalArgumentException("Invalid year");
        }

        Media media = medias.get(id);

        if(media == null){
            throw new NoMediaAvailabelException("The media is not present");
        }

        media.setArtist(artist);
        media.setTitle(title);
        media.setGenre(genre);
        media.setYear(year);
    }

    public List<Media> getMediaSortedByTitle(){
        List<Media> mediaSorted = new ArrayList<>(medias.values());

        Comparator<Media> comparator = Comparator.comparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER);
        mediaSorted.sort(comparator);

        return mediaSorted;
    }

    public List<Media> getMediaSortedByYear(){
        List<Media> mediaSorted = new ArrayList<>(medias.values());

        Comparator<Media> comparator =
                Comparator.comparing(Media::getYear).reversed();

        mediaSorted.sort(comparator);

        return mediaSorted;
    }

    public List<Media> getMediaSortedByArtist(){
        List<Media> mediaSorted = new ArrayList<>(medias.values());

        Comparator<Media> comparator = Comparator.comparing(Media::getArtist, String.CASE_INSENSITIVE_ORDER);
        mediaSorted.sort(comparator);

        return mediaSorted;
    }

    public List<Media> getMediaSortedByArtistAndTitle(){
        List<Media> mediaSorted = new ArrayList<>(medias.values());

        Comparator<Media> comparator = Comparator.comparing(Media::getArtist, String.CASE_INSENSITIVE_ORDER).thenComparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER);
        mediaSorted.sort(comparator);

        return mediaSorted;
    }

    public List<Media> getMediaSortedByArtistYearTitle(){
        List<Media> mediaSorted = new ArrayList<>(medias.values());

        Comparator<Media> comparator = Comparator.comparing(Media::getArtist, String.CASE_INSENSITIVE_ORDER).thenComparing(Media::getYear, Comparator.reverseOrder()).thenComparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER);
        mediaSorted.sort(comparator);

        return mediaSorted;
    }
}
