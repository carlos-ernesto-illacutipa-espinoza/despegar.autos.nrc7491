package com.nrc74901.despegar.autos;

import org.junit.Test;
import static org.junit.Assert.*;

public class AutoTest {

    @Test
    public void testCrearAutoValido() {
        Auto auto = new Auto(1, "Toyota", "Yaris", "Medium Cars", 5, 2, true, true, 0);

        assertEquals(1, auto.getId());
        assertEquals("Toyota", auto.getMarca());
        assertEquals("Yaris", auto.getModelo());
        assertEquals("Medium Cars", auto.getVehicleSize());
        assertEquals(5, auto.getCapacidadPersonas());
        assertEquals(2, auto.getCapacidadValijas());
        assertTrue(auto.tieneAireAcondicionado());
        assertTrue(auto.esTransmisionAutomatica());
        assertEquals(0, auto.getKilometraje());
    }
}
