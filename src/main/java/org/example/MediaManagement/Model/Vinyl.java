package org.example.MediaManagement.Model;

import org.example.MediaManagement.Enum.RPM;
import org.example.MediaManagement.Enum.Type;

public class Vinyl extends Media implements RpmSupport, Processable{
    private RPM rpmType;

    public Vinyl(String id, String artist, String title, String genre, int year,RPM rpmType){
        super(id, artist, title, genre, year, Type.VINYL);
        setRpmType(rpmType);
    }

    @Override
    public RPM getRpm() {
        return rpmType;
    }

    public void setRpmType(RPM rpmType) {
        if(rpmType == null){
            throw new IllegalArgumentException("Invalid rpm");
        }
        this.rpmType = rpmType;
    }


    @Override
    public String toString() {
        return super.toString() + "\nRPM: " + getRpm();
    }

    @Override
    public void process() {
        System.out.println("Processing Vinyl");

    }
}


