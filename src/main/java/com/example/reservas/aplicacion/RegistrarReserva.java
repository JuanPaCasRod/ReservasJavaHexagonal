package com.example.reservas.aplicacion;

import com.example.reservas.dominio.PuertoReservas;
import com.example.reservas.dominio.Reserva;

public class RegistrarReserva {

    private final PuertoReservas puertoReservas;

    public RegistrarReserva(PuertoReservas puertoReservas) {
        this.puertoReservas = puertoReservas;
    }

    public void ejecutar(Reserva reserva) {
        if (puertoReservas.existeConflicto(reserva.sala(), reserva.inicio(), reserva.fin())) {
            throw new IllegalStateException("La sala ya está reservada en ese horario");
        }
        puertoReservas.guardar(reserva);
    }
}
