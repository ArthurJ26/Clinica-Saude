package com.example.clinicasaude;

public class Consulta {
    private int id;
    private int idPaciente;
    private String nomePaciente;
    private String dataConsulta;
    private String horaConsulta;
    private String observacoes;
    private String status;

    public Consulta(int idPaciente, String nomePaciente, String data, String hora, String obs, String status) {
        this.idPaciente = idPaciente;
        this.nomePaciente = nomePaciente;
        this.dataConsulta = data;
        this.horaConsulta = hora;
        this.observacoes = obs;
        this.status = status;
    }

    public int getId() { return id; }
    public int getIdPaciente() { return idPaciente; }
    public String getNomePaciente() { return nomePaciente; }
    public String getDataConsulta() { return dataConsulta; }
    public String getHoraConsulta() { return horaConsulta; }
    public String getObservacoes() { return observacoes; }
    public String getStatus() { return status; }
}
