package com.example.apptempoapo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.apptempoapo.model.Forecast;
import com.example.apptempoapo.model.WeatherResponse;
import com.example.apptempoapo.network.RetrofitClient;
import com.example.apptempoapo.network.WeatherApiService;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherFragment extends Fragment {

    private RecyclerView recyclerView;
    private WeatherAdapter adapter;
    private List<Forecast> forecastList = new ArrayList<>();
    private ProgressBar progressBar;
    private SharedViewModel sharedViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_weather, container, false);
        recyclerView = view.findViewById(R.id.weather_recycler_view);
        progressBar = view.findViewById(R.id.progress_bar);
        setupRecyclerView();
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        sharedViewModel.getCityName().observe(getViewLifecycleOwner(), this::fetchWeatherData);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new WeatherAdapter(forecastList);
        recyclerView.setAdapter(adapter);
    }

    private void fetchWeatherData(String cityName) {
        if (cityName == null || cityName.isEmpty()) return;

        setLoading(true);

        WeatherApiService service = RetrofitClient.getClient().create(WeatherApiService.class);
        Call<WeatherResponse> call = service.getWeather(BuildConfig.HG_BRASIL_API_KEY, cityName);

        call.enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(@NonNull Call<WeatherResponse> call, @NonNull Response<WeatherResponse> response) {
                setLoading(false);
                if (response.isSuccessful() && response.body() != null && response.body().getResults() != null) {
                    forecastList.clear();
                    forecastList.addAll(response.body().getResults().getForecast());
                    adapter.notifyDataSetChanged();
                } else {
                    showError("Nenhum dado encontrado para a cidade informada.");
                }
            }

            @Override
            public void onFailure(@NonNull Call<WeatherResponse> call, @NonNull Throwable t) {
                setLoading(false);
                showError("Falha na conexão. Verifique sua internet.");
            }
        });
    }

    private void setLoading(boolean isLoading) {
        if (isLoading) {
            progressBar.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            progressBar.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    private void showError(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
    }
}
