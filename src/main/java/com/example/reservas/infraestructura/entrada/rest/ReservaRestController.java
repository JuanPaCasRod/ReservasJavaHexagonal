package com.example.reservas.infraestructura.entrada.rest;

import java.time.LocalDateTime;
import com.example.reservas.aplicacion.RegistrarReserva;
import com.example.reservas.dominio.Reserva;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservas")
class ReservaRestController {

    private final RegistrarReserva registrarReserva;

    ReservaRestController(RegistrarReserva registrarReserva) {
        this.registrarReserva = registrarReserva;
    }

    @PostMapping
    ResponseEntity<Void> registrar(@RequestBody ReservaRequest request) {
        Reserva reserva = new Reserva(
                request.identificador(),
                request.sala(),
                request.inicio(),
                request.fin());
        registrarReserva.ejecutar(reserva);
        return ResponseEntity.accepted().build();
    }

    record ReservaRequest(String identificador, String sala,
            LocalDateTime inicio, LocalDateTime fin) {
    }
}
