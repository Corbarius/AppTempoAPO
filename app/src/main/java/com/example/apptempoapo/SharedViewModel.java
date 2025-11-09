package com.example.apptempoapo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<String> cityName = new MutableLiveData<>();

    public void setCityName(String name) {
        cityName.setValue(name);
    }

    public LiveData<String> getCityName() {
        return cityName;
    }
}
