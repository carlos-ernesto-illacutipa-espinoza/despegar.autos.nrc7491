package com.nrc74901.despegar.autos;

import java.time.temporal.ChronoUnit;

public class ServicioReserva {

    public double calcularCostoTotal(Reserva reserva) {
        if (reserva == null || reserva.getAuto() == null || reserva.getFechaHoraRetiro() == null || reserva.getFechaHoraDevolucion() == null) {
            throw new IllegalArgumentException("La reserva o sus detalles no pueden ser nulos.");
        }

        long dias = ChronoUnit.DAYS.between(reserva.getFechaHoraRetiro(), reserva.getFechaHoraDevolucion());
        if (dias < 0) {
            throw new IllegalArgumentException("La fecha de devolución no puede ser anterior a la fecha de retiro.");
        }
        
        if (dias == 0) {
            dias = 1;
        }

        double tarifaDiaria = getTarifaDiaria(reserva.getAuto());

        return dias * tarifaDiaria;
    }

    private double getTarifaDiaria(Auto auto) {
        if (auto.getVehicleSize() == null) {
            return 70.0;
        }

        switch (auto.getVehicleSize().toLowerCase()) {
            case "small cars":
                return 50.0;
            case "medium cars":
                return 70.0;
            case "large cars":
                return 100.0;
            default:
                return 70.0;
        }
    }

    public String obtenerDetalleReserva(Reserva reserva) {
        double costoTotal = calcularCostoTotal(reserva);
        long dias = ChronoUnit.DAYS.between(reserva.getFechaHoraRetiro(), reserva.getFechaHoraDevolucion());
        if (dias == 0) dias = 1;
        double tarifaDiaria = getTarifaDiaria(reserva.getAuto());

        StringBuilder detalle = new StringBuilder();
        detalle.append("Cliente: ").append(reserva.getCliente().getNombres()).append(" ").append(reserva.getCliente().getApellidos())
               .append("\nAuto: ").append(reserva.getAuto().getMarca()).append(" ").append(reserva.getAuto().getModelo())
               .append("\nLugar de Retiro: ").append(reserva.getLugarRetiro().getAeropuerto())
               .append("\n\nDesglose del Costo:")
               .append("\n- Tarifa Diaria: $").append(String.format("%.2f", tarifaDiaria))
               .append("\n- Días de Alquiler: ").append(dias)
               .append("\n\nCosto Total: $").append(String.format("%.2f", costoTotal));

        return detalle.toString();
    }
}