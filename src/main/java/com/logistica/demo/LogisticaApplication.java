package com.logistica.demo;

import com.logistica.demo.entity.Cliente;
import com.logistica.demo.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class LogisticaApplication implements CommandLineRunner {

    private final ClienteRepository clienteRepository;

    public LogisticaApplication(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(LogisticaApplication.class, args);
    }

    @Override
    public void run(String... args) {
        clienteRepository.deleteAll();

        Cliente c1 = new Cliente(
                "Alicia", "Gomez", "alicia@email.com",
                List.of(
                        new Cliente.Pedido("Portátil", 899.99),
                        new Cliente.Pedido("Ratón", 19.95)
                )
        );

        Cliente c2 = new Cliente(
                "Bruno", "Martinez", "bruno@email.com",
                List.of()
        );

        Cliente c3 = new Cliente(
                "Alicia", "Ruiz", "alicia.ruiz@email.com",
                List.of(
                        new Cliente.Pedido("Impresora", 129.50)
                )
        );

        clienteRepository.save(c1);
        clienteRepository.save(c2);
        clienteRepository.save(c3);

        System.out.println("Clientes encontrados con findAll():");
        System.out.println("----------------------------------");
        for (Cliente c : clienteRepository.findAll()) {
            System.out.println(c);
        }

        System.out.println();
        System.out.println("Clientes encontrados por nombre 'Alicia':");
        System.out.println("--------------------------------------");
        for (Cliente c : clienteRepository.findByNombre("Alicia")) {
            System.out.println(c);
        }
    }
}
