package com.example.reservas.aplicacion;

import java.time.LocalDateTime;
import java.util.Optional;
import com.example.reservas.dominio.PuertoReservas;
import com.example.reservas.dominio.Reserva;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class RegistrarReservaTest {

    @Test
    void cuandoNoExisteConflicto_guardaLaReserva() {
        PuertoReservasFake puerto = new PuertoReservasFake();
        RegistrarReserva casoDeUso = new RegistrarReserva(puerto);

        Reserva reserva = new Reserva("R-001", "SALA-1",
                LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        casoDeUso.ejecutar(reserva);

        Assertions.assertEquals(1, puerto.guardadas);
    }

    private static class PuertoReservasFake implements PuertoReservas {
        int guardadas = 0;

        @Override
        public void guardar(Reserva reserva) {
            guardadas++;
        }

        @Override
        public Optional<Reserva> buscarPorId(String id) {
            return Optional.empty();
        }

        @Override
        public boolean existeConflicto(String sala, LocalDateTime inicio, LocalDateTime fin) {
            return false;
        }
    }
}
