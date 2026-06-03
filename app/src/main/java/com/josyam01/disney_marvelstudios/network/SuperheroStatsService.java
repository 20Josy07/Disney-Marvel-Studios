package com.josyam01.disney_marvelstudios.network;

import com.josyam01.disney_marvelstudios.models.FullSuperhero;
import com.josyam01.disney_marvelstudios.models.Powerstats;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface SuperheroStatsService {
    @GET("{id}")
    Call<FullSuperhero> getFullSuperhero(@Path("id") int id);

    @GET("{id}/powerstats")
    Call<Powerstats> getPowerstats(@Path("id") int id);
}