package com.example.clinicasaude;

public class ConsultaItem {
    private int id;
    private String nome, data, hora, status, obs;

    public ConsultaItem(int id, String nome, String data, String hora, String status, String obs) {
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.hora = hora;
        this.status = status;
        this.obs = obs != null ? obs : "";
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getData() { return data; }
    public String getHora() { return hora; }
    public String getStatus() { return status; }
    public String getObs() { return obs; }
}
