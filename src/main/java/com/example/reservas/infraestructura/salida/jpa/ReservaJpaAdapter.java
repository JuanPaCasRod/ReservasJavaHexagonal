package com.example.reservas.infraestructura.salida.jpa;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.example.reservas.dominio.PuertoReservas;
import com.example.reservas.dominio.Reserva;

@Repository
class ReservaJpaAdapter implements PuertoReservas {

    private final ReservaJpaRepository repository;

    ReservaJpaAdapter(ReservaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void guardar(Reserva reserva) {
        repository.save(ReservaEntity.desdeDominio(reserva));
    }

    @Override
    public Optional<Reserva> buscarPorId(String identificador) {
        return repository.findByIdentificador(identificador).map(ReservaEntity::aDominio);
    }

    @Override
    public boolean existeConflicto(String sala, LocalDateTime inicio, LocalDateTime fin) {
        return repository.existeTraslape(sala, inicio, fin);
    }
}
