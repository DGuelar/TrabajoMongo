package com.logistica.demo.repository;

import com.logistica.demo.entity.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ClienteRepository extends MongoRepository<Cliente, String> {

    List<Cliente> findByNombre(String nombre);

    List<Cliente> findByApellidos(String apellidos);
}
