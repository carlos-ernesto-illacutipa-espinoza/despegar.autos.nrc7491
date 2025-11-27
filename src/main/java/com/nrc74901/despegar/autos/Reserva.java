package com.nrc74901.despegar.autos;

import java.time.LocalDateTime;

public class Reserva {
    private final int id;
    private final Cliente cliente;
    private final Auto auto;
    private final LugarRetiro lugarRetiro;
    private final boolean devolverEnOtroDestino;
    private final LugarRetiro lugarDevolucion;
    private final LocalDateTime fechaHoraRetiro;
    private final LocalDateTime fechaHoraDevolucion;
    private final LocalDateTime fechaReservacion;
    private final boolean esActivo;
    private final String observaciones;

    public Reserva(int id, Cliente cliente, Auto auto, LugarRetiro lugarRetiro,
                   boolean devolverEnOtroDestino, LugarRetiro lugarDevolucion,
                   LocalDateTime fechaHoraRetiro, LocalDateTime fechaHoraDevolucion,
                   LocalDateTime fechaReservacion, boolean esActivo, String observaciones) {
        this.id = id;
        this.cliente = cliente;
        this.auto = auto;
        this.lugarRetiro = lugarRetiro;
        this.devolverEnOtroDestino = devolverEnOtroDestino;
        this.lugarDevolucion = lugarDevolucion;
        this.fechaHoraRetiro = fechaHoraRetiro;
        this.fechaHoraDevolucion = fechaHoraDevolucion;
        this.fechaReservacion = fechaReservacion;
        this.esActivo = esActivo;
        this.observaciones = observaciones;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Auto getAuto() {
        return auto;
    }

    public LugarRetiro getLugarRetiro() {
        return lugarRetiro;
    }

    public boolean isDevolverEnOtroDestino() {
        return devolverEnOtroDestino;
    }

    public LugarRetiro getLugarDevolucion() {
        return lugarDevolucion;
    }

    public LocalDateTime getFechaHoraRetiro() {
        return fechaHoraRetiro;
    }

    public LocalDateTime getFechaHoraDevolucion() {
        return fechaHoraDevolucion;
    }

    public LocalDateTime getFechaReservacion() {
        return fechaReservacion;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public String getObservaciones() {
        return observaciones;
    }
}
