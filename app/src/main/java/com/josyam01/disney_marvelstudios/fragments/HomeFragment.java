package com.josyam01.disney_marvelstudios.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.josyam01.disney_marvelstudios.activities.DetailActivity;
import com.josyam01.disney_marvelstudios.adapters.MarvelAdapter;
import com.josyam01.disney_marvelstudios.databinding.FragmentHomeBinding;
import com.josyam01.disney_marvelstudios.models.Superhero;
import com.josyam01.disney_marvelstudios.network.MarvelApiService;
import com.josyam01.disney_marvelstudios.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private MarvelAdapter adapter;
    private MarvelApiService apiService;
    private List<Superhero> allHeroes = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView();
        setupRetrofit();
        fetchHeroes();
        setupSearch();
    }

    private void setupRecyclerView() {
        adapter = new MarvelAdapter(hero -> {
            Intent intent = new Intent(getActivity(), DetailActivity.class);
            intent.putExtra("character", hero);
            startActivity(intent);
        });
        binding.rvHeroes.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvHeroes.setAdapter(adapter);
    }

    private void setupRetrofit() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(MarvelApiService.class);
    }

    private void fetchHeroes() {
        if (apiService == null) return;

        apiService.getAllSuperheroes().enqueue(new Callback<List<Superhero>>() {
            @Override
            public void onResponse(Call<List<Superhero>> call, Response<List<Superhero>> response) {
                if (!isAdded() || getContext() == null) return;

                if (response.isSuccessful() && response.body() != null) {
                    allHeroes = response.body();
                    adapter.setHeroes(allHeroes);
                } else {
                    Toast.makeText(requireContext(), "Error al obtener datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Superhero>> call, Throwable t) {
                if (isAdded() && getContext() != null) {
                    Toast.makeText(requireContext(), "Error de red: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void setupSearch() {
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String query) {
        List<Superhero> filteredList = new ArrayList<>();
        for (Superhero hero : allHeroes) {
            if (hero.getName().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(hero);
            }
        }
        adapter.setHeroes(filteredList);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}