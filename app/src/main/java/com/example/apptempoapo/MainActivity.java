package com.example.apptempoapo;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.apptempoapo.databinding.ActivityMainBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity extends AppCompatActivity {

    private SharedViewModel sharedViewModel;

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher = registerForActivityResult(new ScanContract(),
            result -> {
                if (result.getContents() != null) {
                    sharedViewModel.setCityName(result.getContents());
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        sharedViewModel = new ViewModelProvider(this).get(SharedViewModel.class);

        setupViewPager(binding.viewPager);
        setupTabLayout(binding.tabLayout, binding.viewPager);

        binding.fabQrCode.setOnClickListener(view -> launchQrCodeScanner());

        if (sharedViewModel.getCityName().getValue() == null) {
            sharedViewModel.setCityName("Umuarama");
        }
    }

    private void setupViewPager(ViewPager2 viewPager) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(this);
        viewPagerAdapter.addFragment(new WeatherFragment(), "Clima");
        viewPagerAdapter.addFragment(new MapFragment(), "Mapa");
        viewPager.setAdapter(viewPagerAdapter);
    }

    private void setupTabLayout(TabLayout tabLayout, ViewPager2 viewPager) {
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    ViewPagerAdapter adapter = (ViewPagerAdapter) viewPager.getAdapter();
                    if (adapter != null) {
                        tab.setText(adapter.getPageTitle(position));
                        tab.setIcon(position == 0 ? R.drawable.ic_weather : R.drawable.ic_map);
                    }
                }
        ).attach();
    }

    private void launchQrCodeScanner() {
        ScanOptions options = new ScanOptions();
        options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);
        options.setPrompt("Aponte para o QR Code da cidade");
        options.setCameraId(0);
        options.setBeepEnabled(true);
        barcodeLauncher.launch(options);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
