package com.example.reservas.infraestructura.salida.jpa;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.reservas.dominio.Reserva;

@SpringBootTest
@AutoConfigureTestDatabase
class ReservaJpaAdapterIT {

    @Autowired
    private ReservaJpaAdapter adapter;

    @Test
    void guardaYRecuperaReserva() {
        Reserva reserva = new Reserva("R-002", "SALA-2",
                LocalDateTime.now(), LocalDateTime.now().plusHours(2));

        adapter.guardar(reserva);

        Optional<Reserva> recuperada = adapter.buscarPorId("R-002");
        Assertions.assertTrue(recuperada.isPresent());
        Assertions.assertEquals("SALA-2", recuperada.get().sala());
    }

    @Test
    void detectaConflicto() {
        LocalDateTime now = LocalDateTime.now().truncatedTo(java.time.temporal.ChronoUnit.MILLIS);
        Reserva reserva = new Reserva("R-003", "SALA-3", now, now.plusHours(2));
        adapter.guardar(reserva);

        boolean conflicto = adapter.existeConflicto("SALA-3", now.plusHours(1), now.plusHours(3));
        Assertions.assertTrue(conflicto);

        boolean sinConflicto = adapter.existeConflicto("SALA-3", now.plusHours(2), now.plusHours(4));
        Assertions.assertFalse(sinConflicto);
    }
}
