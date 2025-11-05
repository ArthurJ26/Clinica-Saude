package com.example.clinicasaude;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import java.util.Calendar;

public class AgendarActivity extends AppCompatActivity {

    EditText edtData, edtHora, edtObs;
    Button btnSalvar, btnVoltar;
    BancoHelper helper;
    int idUsuario;
    String nomeUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendar);

        edtData = findViewById(R.id.edtData);
        edtHora = findViewById(R.id.edtHora);
        edtObs = findViewById(R.id.edtObs);
        btnSalvar = findViewById(R.id.btnSalvar);
        btnVoltar = findViewById(R.id.btnVoltarPrincipal);
        helper = new BancoHelper(this);

        idUsuario = getIntent().getIntExtra("idUsuario", -1);
        nomeUsuario = getIntent().getStringExtra("nomeUsuario");

        edtData.setOnClickListener(v -> abrirDatePicker());

        edtHora.setOnClickListener(v -> abrirTimePicker());

        btnSalvar.setOnClickListener(v -> salvarConsulta());

        btnVoltar.setOnClickListener(v -> {
            Intent intent = new Intent(AgendarActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void abrirDatePicker() {
        final Calendar calendario = Calendar.getInstance();
        int ano = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    String dataSelecionada = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    edtData.setText(dataSelecionada);
                }, ano, mes, dia);

        dialog.getDatePicker().setMinDate(System.currentTimeMillis()); // impede datas passadas
        dialog.show();
    }

    private void abrirTimePicker() {
        final Calendar calendario = Calendar.getInstance();
        int hora = calendario.get(Calendar.HOUR_OF_DAY);
        int minuto = calendario.get(Calendar.MINUTE);

        TimePickerDialog dialog = new TimePickerDialog(this,
                (view, hourOfDay, minute1) -> {
                    String horaSelecionada = String.format("%02d:%02d", hourOfDay, minute1);
                    edtHora.setText(horaSelecionada);
                }, hora, minuto, true);
        dialog.show();
    }

    private void salvarConsulta() {
        String data = edtData.getText().toString().trim();
        String hora = edtHora.getText().toString().trim();
        String obs = edtObs.getText().toString().trim();

        if (data.isEmpty() || hora.isEmpty()) {
            Toast.makeText(this, "Preencha data e hora da consulta", Toast.LENGTH_SHORT).show();
            return;
        }

        if (idUsuario == -1) {
            Toast.makeText(this, "Erro: usuário não identificado. Faça login novamente.", Toast.LENGTH_LONG).show();
            return;
        }

        SQLiteDatabase db = null;
        long resultado = -1;

        try {
            db = helper.getWritableDatabase();

            ContentValues valores = new ContentValues();
            valores.put("idUsuario", idUsuario);
            valores.put("nomeUsuario", nomeUsuario != null ? nomeUsuario : "");
            valores.put("dataConsulta", data);
            valores.put("horaConsulta", hora);
            valores.put("observacoes", obs);
            valores.put("status", "Pendente");

            resultado = db.insertOrThrow("consultas", null, valores);

            if (resultado != -1) {
                Toast.makeText(this, "Consulta agendada com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao agendar consulta (resultado -1).", Toast.LENGTH_LONG).show();
            }

        } catch (Exception e) {

            Toast.makeText(this, "Erro SQLite: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        } finally {
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
    }
}
