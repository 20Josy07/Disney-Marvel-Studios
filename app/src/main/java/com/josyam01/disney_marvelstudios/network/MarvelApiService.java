package com.josyam01.disney_marvelstudios.network;

import com.josyam01.disney_marvelstudios.models.Superhero;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface MarvelApiService {
    // Esta API es pública y devuelve todos los héroes en una lista simple sin necesidad de llaves
    @GET("all.json")
    Call<List<Superhero>> getAllSuperheroes();
}