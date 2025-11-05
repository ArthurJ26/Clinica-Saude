package com.example.clinicasaude;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    TextView txtBoasVindas;
    Button btnAgendar, btnVerConsultas, btnLogout;
    int idUsuario;
    String nomeUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtBoasVindas = findViewById(R.id.txtBoasVindas);
        btnAgendar = findViewById(R.id.btnAgendar);
        btnVerConsultas = findViewById(R.id.btnVerConsultas);
        btnLogout = findViewById(R.id.btnLogout);

        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        nomeUsuario = getIntent().getStringExtra("nomeUsuario");

        if (nomeUsuario == null || nomeUsuario.trim().isEmpty()) {
            nomeUsuario = "Usuário";
        }

        txtBoasVindas.setText("Olá, " + nomeUsuario + "!");

        btnAgendar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AgendarActivity.class);
            intent.putExtra("idUsuario", idUsuario);
            intent.putExtra("nomeUsuario", nomeUsuario);
            startActivity(intent);
        });

        btnVerConsultas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ConsultasActivity.class);
            intent.putExtra("idUsuario", idUsuario);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logout realizado com sucesso!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
