package org.example.dto;

public class MultaResponse {
    private String titulo;
    private int dias;
    private double tarifaDiaria;
    private boolean esEstudiante;
    private double multaBase;
    private double descuento;
    private double multaFinal;

    // Constructor con todos los campos
    public MultaResponse(String titulo, int dias, double tarifaDiaria, boolean esEstudiante,
                         double multaBase, double descuento, double multaFinal) {
        this.titulo = titulo;
        this.dias = dias;
        this.tarifaDiaria = tarifaDiaria;
        this.esEstudiante = esEstudiante;
        this.multaBase = multaBase;
        this.descuento = descuento;
        this.multaFinal = multaFinal;
    }

    // Getters (necesarios para que Spring convierta a JSON)
    public String getTitulo() { return titulo; }
    public int getDias() { return dias; }
    public double getTarifaDiaria() { return tarifaDiaria; }
    public boolean isEsEstudiante() { return esEstudiante; }
    public double getMultaBase() { return multaBase; }
    public double getDescuento() { return descuento; }
    public double getMultaFinal() { return multaFinal; }
}