package com.example.reservas.dominio;

import java.util.Optional;

public interface PuertoReservas {
    void guardar(Reserva reserva);
    Optional<Reserva> buscarPorId(String identificador);
    boolean existeConflicto(String sala, java.time.LocalDateTime inicio, java.time.LocalDateTime fin);
}
