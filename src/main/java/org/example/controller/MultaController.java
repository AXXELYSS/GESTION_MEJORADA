package org.example.controller;

import org.example.LibraryFineService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/multas")
public class MultaController {

    private final LibraryFineService service = new LibraryFineService();

    @GetMapping("/calcular")
    public double calcularMulta(
            @RequestParam int dias,
            @RequestParam double tarifaDiaria,
            @RequestParam boolean esEstudiante) {
        return service.calcularMultaFinal(dias, tarifaDiaria, esEstudiante);
    }
}