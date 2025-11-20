package com.example.ep_empresas_20_11_25.api;


import com.example.ep_empresas_20_11_25.empresas;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("Empresas")
    Call<List<empresas>> getEmpresas();

}
