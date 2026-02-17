package org.example.repository;

import org.example.domain.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IClienteRepository extends MongoRepository<Cliente, String> {
}
