package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryFineServiceTest {

    private final LibraryFineService service = new LibraryFineService();

    @Test
    void testMultaEstudianteRecibeDescuento() {
        double resultado = service.calcularMultaFinal(10, 5.0, true);
        assertEquals(25.0, resultado, 0.001);
    }

    @Test
    void testMultaGeneralSinDescuento() {
        double resultado = service.calcularMultaFinal(10, 5.0, false);
        assertEquals(50.0, resultado, 0.001);
    }

    @Test
    void testValoresNegativosLanzanError() {
        assertThrows(IllegalArgumentException.class, () ->
                service.calcularMultaFinal(-1, 5.0, false)
        );
    }

    @Test
void testDescuentoEstudiante() {
    double descuento = service.calcularDescuento(10, 5.0, true);
    assertEquals(25.0, descuento, 0.001); // 10*5 = 50, descuento = 50*0.5 = 25
}

@Test
void testDescuentoNoEstudiante() {
    double descuento = service.calcularDescuento(10, 5.0, false);
    assertEquals(0.0, descuento, 0.001);
}
}