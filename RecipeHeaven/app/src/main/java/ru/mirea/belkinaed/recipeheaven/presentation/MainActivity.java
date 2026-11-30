package ru.mirea.belkinaed.recipeheaven.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.belkinaed.recipeheaven.R;

public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;

    private TextView tvWeather;
    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private Button btnLogout;
    private Button btnLogin;
    private Button btnFilterByWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvWeather = findViewById(R.id.tvWeather);
        btnLogout = findViewById(R.id.btnLogout);
        btnLogin = findViewById(R.id.btnLogin);
        btnFilterByWeather = findViewById(R.id.btnFilterByWeather);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recipeAdapter = new RecipeAdapter();
        recyclerView.setAdapter(recipeAdapter);

        viewModel = new ViewModelProvider(this, new MainViewModelFactory(this)).get(MainViewModel.class);

        viewModel.getIsUserLoggedIn().observe(this, isLoggedIn -> {
            if (Boolean.TRUE.equals(isLoggedIn)) {
                btnLogout.setVisibility(View.VISIBLE);
                btnLogin.setVisibility(View.GONE);
            } else {
                btnLogout.setVisibility(View.GONE);
                btnLogin.setVisibility(View.VISIBLE);
            }
        });

        viewModel.getCombinedDataLiveData().observe(this, combinedData -> {
            if (combinedData != null) {
                tvWeather.setText("Текущая погода: " + combinedData.getWeather());
            }
        });

        viewModel.getRecipesLiveData().observe(this, recipes -> {
            if (recipes != null) {
                recipeAdapter.setItems(recipes);
            }
        });

        viewModel.getLogOutSuccess().observe(this, isLoggedOut -> {
            if (isLoggedOut) {
                Toast.makeText(MainActivity.this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, AuthActivity.class);
                startActivity(intent);
                finish();
            }
        });

        btnFilterByWeather.setOnClickListener(v -> viewModel.filterByWeather());

        btnLogout.setOnClickListener(v -> viewModel.logout());

        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AuthActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (viewModel != null) {
            viewModel.checkUserStatus();
        }
    }
}
