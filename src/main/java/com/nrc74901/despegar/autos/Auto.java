package com.nrc74901.despegar.autos;

public class Auto {
    private final int id;
    private final String marca;
    private final String modelo;
    private final String vehicleSize;
    private final int capacidadPersonas;
    private final int capacidadValijas;
    private final boolean aireAcondicionado;
    private final boolean transmisionAutomatica;
    private final int kilometraje;

    public Auto(int id, String marca, String modelo, String vehicleSize, int capacidadPersonas, int capacidadValijas,
                boolean aireAcondicionado, boolean transmisionAutomatica, int kilometraje) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.vehicleSize = vehicleSize;
        this.capacidadPersonas = capacidadPersonas;
        this.capacidadValijas = capacidadValijas;
        this.aireAcondicionado = aireAcondicionado;
        this.transmisionAutomatica = transmisionAutomatica;
        this.kilometraje = kilometraje;
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getVehicleSize() {
        return vehicleSize;
    }

    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public int getCapacidadValijas() {
        return capacidadValijas;
    }

    public boolean tieneAireAcondicionado() {
        return aireAcondicionado;
    }

    public boolean esTransmisionAutomatica() {
        return transmisionAutomatica;
    }

    public int getKilometraje() {
        return kilometraje;
    }
}
