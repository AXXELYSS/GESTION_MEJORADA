package org.example.controller;

import org.example.LibraryFineService;
import org.example.dto.MultaResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/multas")
public class MultaController {

    private final LibraryFineService service = new LibraryFineService();

    @GetMapping("/calcular")
    public MultaResponse calcularMulta(
            @RequestParam(required = false, defaultValue = "Sin título") String titulo,
            @RequestParam int dias,
            @RequestParam double tarifaDiaria,
            @RequestParam boolean esEstudiante) {

        // Calcular valores
        double multaBase = dias * tarifaDiaria;
        double descuento = service.calcularDescuento(dias, tarifaDiaria, esEstudiante);
        double multaFinal = service.calcularMultaFinal(dias, tarifaDiaria, esEstudiante);

        return new MultaResponse(titulo, dias, tarifaDiaria, esEstudiante,
                multaBase, descuento, multaFinal);
    }
}