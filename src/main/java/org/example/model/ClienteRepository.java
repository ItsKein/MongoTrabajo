package org.example.model;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends MongoRepository<Cliente, String> {

    List<Cliente> findByNombre(String nombre);
    List<Cliente> findByApellidos(String apellidos);
    Optional<Cliente> findByEmail(String email);
}
