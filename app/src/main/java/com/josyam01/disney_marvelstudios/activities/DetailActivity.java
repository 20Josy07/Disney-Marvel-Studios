package com.josyam01.disney_marvelstudios.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import android.util.Log;
import com.josyam01.disney_marvelstudios.databinding.ActivityDetailBinding;
import com.josyam01.disney_marvelstudios.models.FullSuperhero;
import com.josyam01.disney_marvelstudios.models.Powerstats;
import com.josyam01.disney_marvelstudios.models.Superhero;
import com.josyam01.disney_marvelstudios.network.SuperheroStatsService;
import com.josyam01.disney_marvelstudios.utils.Constants;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import okhttp3.OkHttpClient;
import java.util.concurrent.TimeUnit;

public class DetailActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Superhero hero = (Superhero) getIntent().getSerializableExtra("character");

        if (hero != null) {
            binding.tvDetailName.setText(hero.getName());
            binding.tvDetailDescription.setText(hero.getDescription());

            Glide.with(this)
                    .load(hero.getImageUrl())
                    .into(binding.ivDetailImage);

            // Llamada al SEGUNDO servicio web para obtener TODO el detalle
            fetchFullSuperheroData(hero.getId());
        }

        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void fetchFullSuperheroData(int heroId) {
        Log.d("MARVEL_DEBUG", "Iniciando fetch para ID: " + heroId);
        binding.pbLoading.setVisibility(android.view.View.VISIBLE);
        binding.tvStats.setText("Obteniendo detalles adicionales...");

        // Configuración de timeouts extendidos para evitar SocketTimeoutException
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.SUPERHERO_API_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        SuperheroStatsService service = retrofit.create(SuperheroStatsService.class);
        service.getFullSuperhero(heroId).enqueue(new Callback<FullSuperhero>() {
            @Override
            public void onResponse(Call<FullSuperhero> call, Response<FullSuperhero> response) {
                binding.pbLoading.setVisibility(android.view.View.GONE);
                Log.d("MARVEL_DEBUG", "URL llamada: " + call.request().url());
                if (response.isSuccessful() && response.body() != null) {
                    FullSuperhero data = response.body();
                    Log.d("MARVEL_DEBUG", "Respuesta recibida correctamente");
                    
                    if ("success".equals(data.response)) {
                        displayFullData(data);
                    } else {
                        Log.e("MARVEL_DEBUG", "Error de API: " + data.response);
                        binding.tvStats.setText("Datos no disponibles en SuperheroAPI para este ID.");
                    }
                } else {
                    Log.e("MARVEL_DEBUG", "Error HTTP: " + response.code());
                    binding.tvStats.setText("Error en el servidor de estadísticas.");
                }
            }

            @Override
            public void onFailure(Call<FullSuperhero> call, Throwable t) {
                binding.pbLoading.setVisibility(android.view.View.GONE);
                Log.e("MARVEL_DEBUG", "Fallo de red/timeout: " + t.getMessage());
                binding.tvStats.setText("La conexión ha expirado. Reintenta en unos segundos.");
            }
        });
    }

    private void displayFullData(FullSuperhero data) {
        StringBuilder sb = new StringBuilder();
        
        // Powerstats
        if (data.powerstats != null) {
            sb.append("PODERES:\n");
            sb.append("• Inteligencia: ").append(formatStat(data.powerstats.intelligence)).append("\n");
            sb.append("• Fuerza: ").append(formatStat(data.powerstats.strength)).append("\n");
            sb.append("• Velocidad: ").append(formatStat(data.powerstats.speed)).append("\n");
            sb.append("• Durabilidad: ").append(formatStat(data.powerstats.durability)).append("\n");
            sb.append("• Poder: ").append(formatStat(data.powerstats.power)).append("\n");
            sb.append("• Combate: ").append(formatStat(data.powerstats.combat)).append("\n\n");
        }

        // Biography
        if (data.biography != null) {
            sb.append("BIOGRAFÍA:\n");
            sb.append("• Nombre completo: ").append(formatStat(data.biography.fullName)).append("\n");
            sb.append("• Lugar de nacimiento: ").append(formatStat(data.biography.placeOfBirth)).append("\n");
            sb.append("• Primera aparición: ").append(formatStat(data.biography.firstAppearance)).append("\n");
            sb.append("• Bando: ").append(formatStat(data.biography.alignment)).append("\n\n");
        }

        // Appearance
        if (data.appearance != null) {
            sb.append("APARIENCIA:\n");
            sb.append("• Género: ").append(formatStat(data.appearance.gender)).append("\n");
            sb.append("• Raza: ").append(formatStat(data.appearance.race)).append("\n");
            if (data.appearance.height != null && data.appearance.height.length > 1) {
                sb.append("• Altura: ").append(formatStat(data.appearance.height[1])).append("\n");
            }
            if (data.appearance.weight != null && data.appearance.weight.length > 1) {
                sb.append("• Peso: ").append(formatStat(data.appearance.weight[1])).append("\n");
            }
            sb.append("\n");
        }

        // Work & Connections
        if (data.work != null) {
            sb.append("TRABAJO:\n");
            sb.append("• Ocupación: ").append(formatStat(data.work.occupation)).append("\n");
            sb.append("• Base: ").append(formatStat(data.work.base)).append("\n\n");
        }

        if (data.connections != null) {
            sb.append("CONEXIONES:\n");
            sb.append("• Grupos: ").append(formatStat(data.connections.groupAffiliation)).append("\n");
            sb.append("• Parientes: ").append(formatStat(data.connections.relatives)).append("\n");
        }

        binding.tvStats.setText(sb.toString());
    }

    private String formatStat(String value) {
        return (value == null || "null".equals(value)) ? "N/A" : value;
    }
}
