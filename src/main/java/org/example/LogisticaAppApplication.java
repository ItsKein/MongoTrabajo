package org.example;

import org.example.model.Cliente;
import org.example.model.ClienteRepository;
import org.example.model.Pedido;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class LogisticaAppApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(LogisticaAppApplication.class);
    private final ClienteRepository clienteRepository;

    public LogisticaAppApplication(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(LogisticaAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        log.info("=== LIMPIANDO BASE DE DATOS ===");
        clienteRepository.deleteAll();
        log.info("Base de datos vaciada correctamente.");

        log.info("=== INSERTANDO CLIENTES ===");

        Cliente alicia = new Cliente(
                "Alicia", "García López", "alicia.garcia@logistica.com",
                Arrays.asList(
                        new Pedido("Laptop Dell XPS 15", 1299.99),
                        new Pedido("Ratón Inalámbrico Logitech", 45.50)
                )
        );

        Cliente carlos = new Cliente(
                "Carlos", "Martínez Ruiz", "carlos.martinez@logistica.com"
        );

        Cliente elena = new Cliente(
                "Elena", "Sánchez Pérez", "elena.sanchez@logistica.com",
                List.of(new Pedido("Monitor Samsung 27\"", 349.00))
        );

        clienteRepository.save(alicia);
        log.info("Cliente guardado: {}", alicia);
        clienteRepository.save(carlos);
        log.info("Cliente guardado: {}", carlos);
        clienteRepository.save(elena);
        log.info("Cliente guardado: {}", elena);

        log.info("=== Clientes encontrados con findAll(): ===");
        clienteRepository.findAll().forEach(c -> log.info(c.toString()));

        log.info("=== Cliente encontrado por nombre 'Alicia': ===");
        clienteRepository.findByNombre("Alicia")
                .forEach(c -> log.info(c.toString()));

        log.info("=== Clientes encontrados por apellidos 'Sánchez Pérez': ===");
        clienteRepository.findByApellidos("Sánchez Pérez")
                .forEach(c -> log.info(c.toString()));

        log.info("=== Búsqueda avanzada por email (findByEmail): ===");
        clienteRepository.findByEmail("carlos.martinez@logistica.com")
                .ifPresentOrElse(
                        c -> log.info("Encontrado: {}", c),
                        () -> log.warn("No se encontró ningún cliente con ese email")
                );

        log.info("=== TOTAL DE CLIENTES EN BASE DE DATOS: {} ===", clienteRepository.count());
    }
}