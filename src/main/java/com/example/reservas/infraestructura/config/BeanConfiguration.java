package com.example.reservas.infraestructura.config;

import com.example.reservas.aplicacion.RegistrarReserva;
import com.example.reservas.dominio.PuertoReservas;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public RegistrarReserva registrarReserva(PuertoReservas puertoReservas) {
        return new RegistrarReserva(puertoReservas);
    }
}
