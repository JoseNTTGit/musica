package com.example.mp0489_nf02_rodriguezgutierrez_josemanuel_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class StartActivity extends AppCompatActivity {

    private DataBaseSQL db;
    private ListView listaAudios;
    private ArrayList<String> audios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        db = new DataBaseSQL(this);
        setContentView(R.layout.activity_start);

        listaAudios = findViewById(R.id.lista1_start);
        Button botonAdd = findViewById(R.id.boton_add_start);
        Button botonSalir = findViewById(R.id.boton_salir_start);

        botonAdd.setOnClickListener(v -> startActivity(new Intent(this, CrearActivity.class)));
        botonSalir.setOnClickListener(v -> System.exit(0));

        cargarListado();

        listaAudios.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {
                String item = audios.get(position);
                int audioId = extraerId(item);

                Intent i = new Intent(StartActivity.this, ReproductorActivity.class);
                i.putExtra("id", audioId);
                i.putExtra("item", item);
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarListado();
    }

    private void cargarListado() {
        audios = db.getAllAudios();
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, audios);
        listaAudios.setAdapter(adaptador);
    }

    private int extraerId(String item) {
        int punto = item.indexOf('.');
        if (punto == -1) {
            return -1;
        }
        try {
            return Integer.parseInt(item.substring(0, punto).trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

}
