package com.example.ep_empresas_20_11_25;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class empresasRepository {

    private dbHelp dbHelper;

    public empresasRepository(Context context) { dbHelper = new dbHelp(context);}

    // CREATE
    public void addFavorite(empresas s) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("id", s.getId());
        cv.put("Nombre", s.getnombre());
        cv.put("Telefono", s.getContacto());
        cv.put("Domicilio", s.getContacto());
        cv.put("Observaciones", s.getContacto());
        cv.put("Contacto", s.getContacto());
        cv.put("Abreviatura", s.getContacto());



        db.insert("Empresas", null, cv);
        db.close();
    }

}
