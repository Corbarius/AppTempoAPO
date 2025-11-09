package com.example.apptempoapo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.apptempoapo.model.Forecast;
import java.util.List;

public class WeatherAdapter extends RecyclerView.Adapter<WeatherAdapter.WeatherViewHolder> {

    private final List<Forecast> forecastList;
    private int lastPosition = -1;

    public WeatherAdapter(List<Forecast> forecastList) {
        this.forecastList = forecastList;
    }

    @NonNull
    @Override
    public WeatherViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.weather_list_item, parent, false);
        return new WeatherViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WeatherViewHolder holder, int position) {
        Forecast forecast = forecastList.get(position);
        holder.dayTextView.setText(String.format("%s - %s", forecast.getWeekday(), forecast.getDate()));
        holder.descriptionTextView.setText(forecast.getDescription());
        holder.temperatureTextView.setText(String.format("%s°", forecast.getMax()));

        holder.weatherIcon.setImageResource(getWeatherIcon(forecast.getDescription()));

        setAnimation(holder.itemView, position);
    }

    private void setAnimation(View viewToAnimate, int position) {
        if (position > lastPosition) {
            Animation animation = AnimationUtils.loadAnimation(viewToAnimate.getContext(), R.anim.fade_in);
            viewToAnimate.startAnimation(animation);
            lastPosition = position;
        }
    }

    @Override
    public int getItemCount() {
        return forecastList.size();
    }

    @DrawableRes
    private int getWeatherIcon(String description) {
        if (description == null) return R.drawable.ic_weather_placeholder;

        String desc = description.toLowerCase();

        if (desc.contains("tempestade") || desc.contains("trovoadas")) {
            return R.drawable.ic_storm;
        } else if (desc.contains("chuva") || desc.contains("chuvoso")) {
            return R.drawable.ic_rain;
        } else if (desc.contains("sol") || desc.contains("limpo")) {
            return R.drawable.ic_day_sunny;
        } else if (desc.contains("nuvens") || desc.contains("nublado")) {
            return R.drawable.ic_cloudy;
        } else {
            return R.drawable.ic_weather_placeholder;
        }
    }

    static class WeatherViewHolder extends RecyclerView.ViewHolder {
        ImageView weatherIcon;
        TextView dayTextView;
        TextView descriptionTextView;
        TextView temperatureTextView;

        public WeatherViewHolder(@NonNull View itemView) {
            super(itemView);
            weatherIcon = itemView.findViewById(R.id.image_view_weather_icon);
            dayTextView = itemView.findViewById(R.id.text_view_day);
            descriptionTextView = itemView.findViewById(R.id.text_view_description);
            temperatureTextView = itemView.findViewById(R.id.text_view_temperature);
        }
    }

    @Override
    public void onViewDetachedFromWindow(@NonNull WeatherViewHolder holder) {
        super.onViewDetachedFromWindow(holder);
        holder.itemView.clearAnimation();
    }
}
