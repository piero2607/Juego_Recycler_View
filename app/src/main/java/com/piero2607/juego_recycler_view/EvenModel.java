package com.piero2607.juego_recycler_view;

public class EvenModel {
    public String evenName;
    public String evenDate;
    public String evenLocation;

    public boolean fallo=false;

    public EvenModel(String evenName, String evenDate, String evenLocation) {
        this.evenName = evenName;
        this.evenDate = evenDate;
        this.evenLocation = evenLocation;
    }

    public String getEvenName() {
        return evenName;
    }

    public String getEvenDate() {
        return evenDate;
    }

    public String getEvenLocation() {
        return evenLocation;
    }
}
