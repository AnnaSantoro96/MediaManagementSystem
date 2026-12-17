package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.Type;

public class Vinyl extends Media {
    private String rpmType;

    public Vinyl(String id, String artist, String title, String genre, int year,String rpmType){
        super(id, artist, title, genre, year, Type.VINYL);
        setRpmType(rpmType);
    }

    public String getRpmType() {
        return rpmType;
    }

    public void setRpmType(String rpmType) {
        if(rpmType == null || rpmType.isBlank()){
            throw new IllegalArgumentException("Invalid rpm");
        }
        this.rpmType = rpmType;
    }


    @Override
    public String toString() {
        return super.toString() + "\nRPM: " + getRpmType();
    }
}
