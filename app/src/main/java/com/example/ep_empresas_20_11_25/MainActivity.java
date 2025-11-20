package com.example.ep_empresas_20_11_25;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ep_empresas_20_11_25.api.ApiClient;
import com.example.ep_empresas_20_11_25.api.ApiService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.rvEmpresas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.getEmpresas().enqueue(new Callback<List<empresas>>() {
            @Override
            public void onResponse(Call<List<empresas>> call, Response<List<empresas>> response) {
                if (response.isSuccessful()) {
                    List<empresas> empresas = response.body();

                    EmpresasAdapter adapter = new EmpresasAdapter(MainActivity.this, empresas);
                    rv.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<empresas>> call, Throwable t) {
                System.out.println("Error API: " + t.getMessage());
            }
        });
    }
}