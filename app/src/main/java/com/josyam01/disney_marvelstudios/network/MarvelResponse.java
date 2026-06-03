package com.josyam01.disney_marvelstudios.network;

import com.josyam01.disney_marvelstudios.models.MarvelCharacter;
import java.util.List;

public class MarvelResponse {
    private Data data;

    public Data getData() { return data; }

    public static class Data {
        private List<MarvelCharacter> results;
        public List<MarvelCharacter> getResults() { return results; }
    }
}