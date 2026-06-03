package com.josyam01.disney_marvelstudios.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class FullSuperhero implements Serializable {
    public String response;
    public String id;
    public String name;
    public Powerstats powerstats;
    public Biography biography;
    public Appearance appearance;
    public Work work;
    public Connections connections;
    public Image image;

    public static class Biography implements Serializable {
        @SerializedName("full-name")
        public String fullName;
        @SerializedName("alter-egos")
        public String alterEgos;
        public String[] aliases;
        @SerializedName("place-of-birth")
        public String placeOfBirth;
        @SerializedName("first-appearance")
        public String firstAppearance;
        public String publisher;
        public String alignment;
    }

    public static class Appearance implements Serializable {
        public String gender;
        public String race;
        public String[] height;
        public String[] weight;
        @SerializedName("eye-color")
        public String eyeColor;
        @SerializedName("hair-color")
        public String hairColor;
    }

    public static class Work implements Serializable {
        public String occupation;
        public String base;
    }

    public static class Connections implements Serializable {
        @SerializedName("group-affiliation")
        public String groupAffiliation;
        public String relatives;
    }

    public static class Image implements Serializable {
        public String url;
    }
}