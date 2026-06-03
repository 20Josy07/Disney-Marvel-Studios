package com.josyam01.disney_marvelstudios.models;

import java.io.Serializable;

public class Superhero implements Serializable {
    private int id;
    private String name;
    private Images images;
    private Biography biography;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getImageUrl() { return images != null ? images.lg : ""; }
    public String getPublisher() { return biography != null ? biography.publisher : "Desconocido"; }
    public String getDescription() { 
        return "Editorial: " + getPublisher() + ". Nombre real: " + (biography != null ? biography.fullName : "N/A");
    }

    public static class Images implements Serializable {
        public String lg;
    }

    public static class Biography implements Serializable {
        public String fullName;
        public String publisher;
    }
}