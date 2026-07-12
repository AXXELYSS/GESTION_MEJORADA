package org.example;

public class LibraryFineService {
    private static final double DESCUENTO_ESTUDIANTE = 0.50;

    public double calcularMultaFinal(int dias, double tarifaDiaria, boolean esEstudiante) {
        if (dias < 0 || tarifaDiaria < 0) {
            throw new IllegalArgumentException("Los valores no pueden ser negativos");
        }

        double totalBase = dias * tarifaDiaria;
        return esEstudiante ? totalBase * DESCUENTO_ESTUDIANTE : totalBase;
    }

    public double calcularDescuento(int dias, double tarifaDiaria, boolean esEstudiante) {
    if (dias < 0 || tarifaDiaria < 0) {
        throw new IllegalArgumentException("Los valores no pueden ser negativos");
    }
    double totalBase = dias * tarifaDiaria;
    return esEstudiante ? totalBase * DESCUENTO_ESTUDIANTE : 0.0;
}
}