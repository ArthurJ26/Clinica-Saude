package com.example.clinicasaude;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ConsultaAdapter extends RecyclerView.Adapter<ConsultaAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ConsultaItem> consultas;
    private BancoHelper helper;

    public ConsultaAdapter(Context context, ArrayList<ConsultaItem> consultas) {
        this.context = context;
        this.consultas = consultas;
        helper = new BancoHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_consulta, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ConsultaItem item = consultas.get(position);

        holder.txtInfoConsulta.setText(
                "Paciente: " + item.getNome() +
                        "\nData: " + item.getData() + " às " + item.getHora() +
                        "\nStatus: " + item.getStatus() +
                        "\nObservações: " + (item.getObs().isEmpty() ? "Sem observações." : item.getObs())
        );

        holder.btnEditar.setOnClickListener(v -> editarConsulta(item));
        holder.btnExcluir.setOnClickListener(v -> excluirConsulta(item.getId(), position));
    }

    @Override
    public int getItemCount() {
        return consultas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtInfoConsulta;
        Button btnEditar, btnExcluir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtInfoConsulta = itemView.findViewById(R.id.txtInfoConsulta);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }

    private void editarConsulta(ConsultaItem item) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText edtData = new EditText(context);
        edtData.setHint("Data");
        edtData.setText(item.getData());
        layout.addView(edtData);

        EditText edtHora = new EditText(context);
        edtHora.setHint("Hora");
        edtHora.setText(item.getHora());
        layout.addView(edtHora);

        EditText edtObs = new EditText(context);
        edtObs.setHint("Observações");
        edtObs.setText(item.getObs());
        layout.addView(edtObs);

        new AlertDialog.Builder(context)
                .setTitle("Editar Consulta")
                .setView(layout)
                .setPositiveButton("Salvar", (dialog, which) -> {
                    SQLiteDatabase db = helper.getWritableDatabase();
                    ContentValues values = new ContentValues();
                    values.put("dataConsulta", edtData.getText().toString());
                    values.put("horaConsulta", edtHora.getText().toString());
                    values.put("observacoes", edtObs.getText().toString());
                    db.update("consultas", values, "id = ?", new String[]{String.valueOf(item.getId())});
                    db.close();
                    Toast.makeText(context, "Consulta atualizada!", Toast.LENGTH_SHORT).show();
                    ((ConsultasActivity) context).listarConsultas();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void excluirConsulta(int id, int position) {
        new AlertDialog.Builder(context)
                .setTitle("Cancelar Consulta")
                .setMessage("Tem certeza que deseja cancelar esta consulta?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    SQLiteDatabase db = helper.getWritableDatabase();
                    db.delete("consultas", "id = ?", new String[]{String.valueOf(id)});
                    db.close();
                    consultas.remove(position);
                    notifyItemRemoved(position);
                    Toast.makeText(context, "Consulta cancelada.", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Não", null)
                .show();
    }
}
