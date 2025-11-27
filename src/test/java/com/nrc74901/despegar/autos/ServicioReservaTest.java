package com.nrc74901.despegar.autos;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;

public class ServicioReservaTest {

    private ServicioReserva servicioReserva;
    private Cliente cliente;
    private LugarRetiro lugarRetiro;

    @Before
    public void setUp() {
        servicioReserva = new ServicioReserva();
        cliente = new Cliente(1, "test@test.com", "Juan", "Perez", "DNI", "12345678");
        lugarRetiro = new LugarRetiro(1, "Aeropuerto Test", true);
    }

    @Test
    public void testCalcularCostoTotalAutoMedianoPor5Dias() {
        Auto autoMediano = new Auto(1, "Toyota", "Corolla", "medium cars", 5, 2, true, true, 0);
        LocalDateTime fechaRetiro = LocalDateTime.of(2024, 1, 1, 10, 0);
        LocalDateTime fechaDevolucion = LocalDateTime.of(2024, 1, 6, 10, 0);
        Reserva reserva = new Reserva(1, cliente, autoMediano, lugarRetiro, false, lugarRetiro, fechaRetiro, fechaDevolucion, LocalDateTime.now(), true, "");

        double costoTotal = servicioReserva.calcularCostoTotal(reserva);

        assertEquals("El costo para un auto mediano por 5 días debe ser 350.0", 350.0, costoTotal, 0.01);
    }

    @Test
    public void testCalcularCostoTotalAutoPequenoPor10Dias() {
        Auto autoPequeno = new Auto(2, "Kia", "Picanto", "small cars", 4, 1, true, false, 0);
        LocalDateTime fechaRetiro = LocalDateTime.of(2024, 2, 1, 10, 0);
        LocalDateTime fechaDevolucion = LocalDateTime.of(2024, 2, 11, 10, 0);
        Reserva reserva = new Reserva(2, cliente, autoPequeno, lugarRetiro, false, lugarRetiro, fechaRetiro, fechaDevolucion, LocalDateTime.now(), true, "");

        double costoTotal = servicioReserva.calcularCostoTotal(reserva);

        assertEquals("El costo para un auto pequeño por 10 días debe ser 500.0", 500.0, costoTotal, 0.01);
    }
    
    @Test
    public void testCalcularCostoTotalAutoGrandePor1Dia() {
        Auto autoGrande = new Auto(3, "Ford", "Explorer", "large cars", 7, 4, true, true, 0);
        LocalDateTime fechaRetiro = LocalDateTime.of(2024, 3, 1, 10, 0);
        LocalDateTime fechaDevolucion = LocalDateTime.of(2024, 3, 2, 10, 0);
        Reserva reserva = new Reserva(3, cliente, autoGrande, lugarRetiro, false, lugarRetiro, fechaRetiro, fechaDevolucion, LocalDateTime.now(), true, "");

        double costoTotal = servicioReserva.calcularCostoTotal(reserva);

        assertEquals("El costo para un auto grande por 1 día debe ser 100.0", 100.0, costoTotal, 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalcularCostoTotalConFechaDevolucionAnteriorLanzaExcepcion() {
        Auto auto = new Auto(1, "Toyota", "Corolla", "medium cars", 5, 2, true, true, 0);
        LocalDateTime fechaRetiro = LocalDateTime.of(2024, 1, 10, 10, 0);
        LocalDateTime fechaDevolucion = LocalDateTime.of(2024, 1, 5, 10, 0);
        Reserva reserva = new Reserva(1, cliente, auto, lugarRetiro, false, lugarRetiro, fechaRetiro, fechaDevolucion, LocalDateTime.now(), true, "");

        servicioReserva.calcularCostoTotal(reserva);
    }
}
