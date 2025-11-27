package com.nrc74901.despegar.autos;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;

public class IntegracionReservaTest {

    @Test
    public void testIntegracionServicioReserva() {
        Cliente cliente = new Cliente(1, "ana.gomez@example.com", "Ana", "Gomez", "DNI", "87654321");
        Auto auto = new Auto(1, "Nissan", "Versa", "medium cars", 5, 2, true, true, 0);
        LugarRetiro lugar = new LugarRetiro(1, "Aeropuerto de Cusco", true);

        LocalDateTime fechaRetiro = LocalDateTime.of(2024, 1, 1, 10, 0);
        LocalDateTime fechaDevolucion = LocalDateTime.of(2024, 1, 8, 10, 0);
        Reserva reserva = new Reserva(1, cliente, auto, lugar, false, lugar, fechaRetiro, fechaDevolucion, LocalDateTime.now(), true, "");

        ServicioReserva servicio = new ServicioReserva();

        double costoEsperado = 7 * 70.0;
        double costoCalculado = servicio.calcularCostoTotal(reserva);
        assertEquals(costoEsperado, costoCalculado, 0.01);

        String detalleEsperado = "Cliente: Ana Gomez\n" +
                                 "Auto: Nissan Versa\n" +
                                 "Lugar de Retiro: Aeropuerto de Cusco\n" +
                                 "\nDesglose del Costo:" +
                                 "\n- Tarifa Diaria: $70.00" +
                                 "\n- Días de Alquiler: 7" +
                                 "\n\nCosto Total: $490.00";
        
        String detalleObtenido = servicio.obtenerDetalleReserva(reserva).replaceAll("\\r\\n", "\n");

        assertEquals(detalleEsperado, detalleObtenido);
    }
}