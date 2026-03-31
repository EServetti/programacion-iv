package com.programacion4.unidad3ej1.feature.producto.config;

import com.programacion4.unidad3ej1.feature.producto.models.Producto;
import com.programacion4.unidad3ej1.feature.producto.repositories.ProductoRepository;
import java.util.Random;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductoDataLoader {

    private static final String[] NOMBRES = {
            "Laptop", "Monitor", "Teclado", "Mouse", "Auriculares",
            "Webcam", "Parlante", "Tablet", "Impresora", "Disco externo"
    };

    private static final String[] DESCRIPCIONES = {
            "Ideal para uso doméstico y oficina",
            "Alta resolución y rendimiento",
            "Diseño ergonómico y compacto",
            "Inalámbrico con larga duración de batería",
            "Compatible con todos los dispositivos",
            "Excelente relación calidad-precio"
    };

    @Bean
    public CommandLineRunner cargarProductos(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() > 0) {
                return;
            }

            Random random = new Random();
            int cantidad = 5 + random.nextInt(6); // entre 5 y 10

            for (int i = 0; i < cantidad; i++) {
                Producto producto = new Producto();
                producto.setNombre(NOMBRES[random.nextInt(NOMBRES.length)]);
                producto.setDescripcion(DESCRIPCIONES[random.nextInt(DESCRIPCIONES.length)]);
                producto.setPrecio(100 + random.nextFloat() * 900); // entre 100 y 1000
                producto.setStock(1 + random.nextInt(50));          // entre 1 y 50
                producto.setEstaEliminado(false);

                productoRepository.save(producto);
            }
        };
    }
}