package com.josyam01.disney_marvelstudios.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.josyam01.disney_marvelstudios.databinding.FragmentRequestComicBinding;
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

public class RequestComicFragment extends Fragment {

    private FragmentRequestComicBinding binding;
    private List<String> options = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentRequestComicBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupDropdown();
        fetchOptions();

        binding.btnRequest.setOnClickListener(v -> {
            String selected = binding.spinnerComics.getText().toString();
            String message = binding.etMessage.getText().toString().trim();
            
            if (selected.isEmpty()) {
                binding.tilCharacter.setError("Por favor selecciona un personaje");
            } else {
                binding.tilCharacter.setError(null);
                String successMsg = "Solicitud enviada para: " + selected;
                if (!message.isEmpty()) {
                    successMsg += "\nNota: " + message;
                }
                Toast.makeText(getContext(), successMsg, Toast.LENGTH_LONG).show();
                
                // Limpiar campos tras enviar
                binding.spinnerComics.setText("", false);
                binding.etMessage.setText("");
            }
        });
    }

    private void setupDropdown() {
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, options);
        binding.spinnerComics.setAdapter(adapter);
    }

    private void fetchOptions() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        MarvelApiService apiService = retrofit.create(MarvelApiService.class);

        apiService.getAllSuperheroes().enqueue(new Callback<List<Superhero>>() {
            @Override
            public void onResponse(Call<List<Superhero>> call, Response<List<Superhero>> response) {
                if (isAdded() && response.isSuccessful() && response.body() != null) {
                    options.clear();
                    for (int i = 0; i < Math.min(30, response.body().size()); i++) {
                        options.add(response.body().get(i).getName());
                    }
                    adapter.notifyDataSetChanged();
                }
            }
            @Override
            public void onFailure(Call<List<Superhero>> call, Throwable t) {}
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
