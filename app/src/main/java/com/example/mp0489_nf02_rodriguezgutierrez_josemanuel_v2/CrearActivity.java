package com.example.mp0489_nf02_rodriguezgutierrez_josemanuel_v2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CrearActivity extends AppCompatActivity {

    private DataBaseSQL db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        db = new DataBaseSQL(this);
        setContentView(R.layout.activity_crear);

        EditText editTitulo = findViewById(R.id.edit_titulo_crear);
        EditText editUrl = findViewById(R.id.edit_url_crear);
        Button btnGuardar = findViewById(R.id.boton_guardar_crear);

        btnGuardar.setOnClickListener(v -> {
            String titulo = editTitulo.getText().toString().trim();
            String url = editUrl.getText().toString().trim();

            if (titulo.isEmpty() || url.isEmpty()) {
                Toast.makeText(CrearActivity.this, getString(R.string.todos_campos_obligatorios), Toast.LENGTH_SHORT).show();
                return;
            }

            db.insertarAudio(titulo, url);
            Toast.makeText(CrearActivity.this, getString(R.string.audio_guardado_ok), Toast.LENGTH_SHORT).show();

            Intent i = new Intent(CrearActivity.this, StartActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });
    }
}
