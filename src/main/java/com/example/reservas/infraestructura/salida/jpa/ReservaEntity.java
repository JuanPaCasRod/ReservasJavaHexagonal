package com.example.reservas.infraestructura.salida.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import com.example.reservas.dominio.Reserva;

@Entity(name = "reserva")
class ReservaEntity {

    @Id
    private String identificador;
    private String sala;
    private LocalDateTime inicio;
    private LocalDateTime fin;

    // Default constructor for JPA
    public ReservaEntity() {
    }

    static ReservaEntity desdeDominio(Reserva reserva) {
        ReservaEntity entity = new ReservaEntity();
        entity.identificador = reserva.identificador();
        entity.sala = reserva.sala();
        entity.inicio = reserva.inicio();
        entity.fin = reserva.fin();
        return entity;
    }

    Reserva aDominio() {
        return new Reserva(identificador, sala, inicio, fin);
    }
}
