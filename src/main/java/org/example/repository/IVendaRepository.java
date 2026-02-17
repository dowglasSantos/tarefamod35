package org.example.repository;

import org.example.domain.Venda;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IVendaRepository extends MongoRepository<Venda, String> {
}
