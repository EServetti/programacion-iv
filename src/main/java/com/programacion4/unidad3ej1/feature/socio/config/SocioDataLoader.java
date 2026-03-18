package com.programacion4.unidad3ej1.feature.socio.config;

import com.programacion4.unidad3ej1.feature.socio.models.Socio;
import com.programacion4.unidad3ej1.feature.socio.repositories.SocioRepository;
import java.time.LocalDate;
import java.time.Month;
import java.util.Random;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SocioDataLoader {

    private static final String[] NOMBRES = {
            "Juan", "María", "Pedro", "Lucía", "Carlos", "Ana", "Luis", "Sofía"
    };

    private static final String[] APELLIDOS = {
            "García", "Pérez", "López", "Rodríguez", "Fernández", "Gómez", "Díaz", "Martínez"
    };

    @Bean
    public CommandLineRunner cargarSocios(SocioRepository socioRepository) {
        return args -> {
            if (socioRepository.count() > 0) {
                return;
            }

            Random random = new Random();
            int cantidad = 5 + random.nextInt(6); // entre 5 y 10

            for (int i = 0; i < cantidad; i++) {
                Socio socio = new Socio();
                socio.setNombre(NOMBRES[random.nextInt(NOMBRES.length)]);
                socio.setApellido(APELLIDOS[random.nextInt(APELLIDOS.length)]);

                int year = 1970 + random.nextInt(30);
                Month month = Month.of(1 + random.nextInt(12));
                int day = 1 + random.nextInt(month.length(false));
                socio.setFechaNacimiento(LocalDate.of(year, month, day));

                socioRepository.save(socio);
            }
        };
    }
}

