package com.example.reservas.infraestructura.salida.jpa;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

interface ReservaJpaRepository extends JpaRepository<ReservaEntity, String> {

    @Query("SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END " +
            "FROM reserva r WHERE r.sala = :sala AND " +
            "(r.inicio < :fin AND r.fin > :inicio)")
    boolean existeTraslape(@Param("sala") String sala, @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin);

    Optional<ReservaEntity> findByIdentificador(String identificador);
}
