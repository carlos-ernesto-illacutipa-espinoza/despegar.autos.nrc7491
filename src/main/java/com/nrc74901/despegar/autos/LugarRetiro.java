package com.nrc74901.despegar.autos;

public class LugarRetiro {
    private final int id;
    private final String aeropuerto;
    private final boolean esActivo;

    public LugarRetiro(int id, String aeropuerto, boolean esActivo) {
        this.id = id;
        this.aeropuerto = aeropuerto;
        this.esActivo = esActivo;
    }

    public int getId() {
        return id;
    }

    public String getAeropuerto() {
        return aeropuerto;
    }

    public boolean esActivo() {
        return esActivo;
    }
}
