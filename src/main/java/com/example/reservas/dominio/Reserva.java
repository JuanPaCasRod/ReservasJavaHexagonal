package com.example.reservas.dominio;

import java.time.LocalDateTime;

public class Reserva {

    private final String identificador;
    private final String sala;
    private final LocalDateTime inicio;
    private final LocalDateTime fin;

    public Reserva(String identificador, String sala, LocalDateTime inicio, LocalDateTime fin) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador es obligatorio");
        }
        if (sala == null || sala.isBlank()) {
            throw new IllegalArgumentException("La sala es obligatoria");
        }
        if (inicio == null || fin == null || !fin.isAfter(inicio)) {
            throw new IllegalArgumentException("El rango horario es inválido");
        }
        this.identificador = identificador;
        this.sala = sala;
        this.inicio = inicio;
        this.fin = fin;
    }

    public String identificador() { return identificador; }
    public String sala() { return sala; }
    public LocalDateTime inicio() { return inicio; }
    public LocalDateTime fin() { return fin; }
}
