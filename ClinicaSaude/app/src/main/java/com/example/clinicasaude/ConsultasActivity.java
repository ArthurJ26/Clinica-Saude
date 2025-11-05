package com.example.clinicasaude;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import java.util.ArrayList;

public class ConsultasActivity extends AppCompatActivity {

    RecyclerView recyclerConsultas;
    BancoHelper helper;
    ArrayList<ConsultaItem> consultas;
    ConsultaAdapter adapter;
    int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultas);

        recyclerConsultas = findViewById(R.id.recyclerConsultas);
        recyclerConsultas.setLayoutManager(new LinearLayoutManager(this));

        helper = new BancoHelper(this);

        idUsuario = getIntent().getIntExtra("idUsuario", -1);

        listarConsultas();

        Button btnVoltar = findViewById(R.id.btnVoltarPrincipal);
        btnVoltar.setOnClickListener(v -> {
            Intent intent = new Intent(ConsultasActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }

    public void listarConsultas() {
        consultas = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM consultas WHERE idUsuario = ?",
                new String[]{String.valueOf(idUsuario)}
        );

        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String nome = cursor.getString(cursor.getColumnIndexOrThrow("nomeUsuario"));
            String data = cursor.getString(cursor.getColumnIndexOrThrow("dataConsulta"));
            String hora = cursor.getString(cursor.getColumnIndexOrThrow("horaConsulta"));
            String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));
            String obs = cursor.getString(cursor.getColumnIndexOrThrow("observacoes"));
            consultas.add(new ConsultaItem(id, nome, data, hora, status, obs));
        }

        cursor.close();
        db.close();

        adapter = new ConsultaAdapter(this, consultas);
        recyclerConsultas.setAdapter(adapter);
    }
}
