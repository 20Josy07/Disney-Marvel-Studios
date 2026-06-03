package com.josyam01.disney_marvelstudios.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class MarvelCharacter implements Serializable {
    private int id;
    private String name;
    private String title; // Added for comics
    private String description;
    private Thumbnail thumbnail;

    public int getId() { return id; }
    public String getName() { return name != null ? name : title; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Thumbnail getThumbnail() { return thumbnail; }

    public static class Thumbnail implements Serializable {
        private String path;
        private String extension;

        public String getPath() { return path; }
        public String getExtension() { return extension; }
        
        public String getUrl() {
            if (path == null || extension == null) return null;
            return path.replace("http://", "https://") + "." + extension;
        }
    }
}