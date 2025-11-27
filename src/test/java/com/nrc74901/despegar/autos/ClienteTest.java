package com.nrc74901.despegar.autos;

import org.junit.Test;
import static org.junit.Assert.*;

public class ClienteTest {

    @Test
    public void testCrearClienteValido() {
        Cliente cliente = new Cliente(1, "carlos.perez@example.com", "Carlos", "Perez", "DNI", "12345678");

        assertEquals(1, cliente.getId());
        assertEquals("carlos.perez@example.com", cliente.getCorreo());
        assertEquals("Carlos", cliente.getNombres());
        assertEquals("Perez", cliente.getApellidos());
        assertEquals("DNI", cliente.getTipoDocumento());
        assertEquals("12345678", cliente.getDni());
    }
}
