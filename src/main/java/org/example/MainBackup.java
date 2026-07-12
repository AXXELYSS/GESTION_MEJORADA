package org.example;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class MainBackup {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryFineService fineService = new LibraryFineService();
        List<BookLoan> loans = new ArrayList<>();

        System.out.println("--- Sistema de Gestión de Biblioteca ---");
        System.out.print("Ingrese la tarifa diaria de multa: ");
        double tarifaDiaria = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("¿El usuario es estudiante? (si/no): ");
        boolean esEstudiante = scanner.nextLine().equalsIgnoreCase("si");

        boolean continuar = true;
        while (continuar) {
            System.out.print("Título del libro: ");
            String titulo = scanner.nextLine();
            System.out.print("Días de retraso: ");
            int dias = scanner.nextInt();
            scanner.nextLine();

            loans.add(new BookLoan(titulo, dias));

            double total = fineService.calcularMultaFinal(dias, tarifaDiaria, esEstudiante);
            System.out.println("Multa calculada: $" + total);

            System.out.print("¿Agregar otro? (si/no): ");
            if (scanner.nextLine().equalsIgnoreCase("no")) continuar = false;
        }
        scanner.close();
    }
}