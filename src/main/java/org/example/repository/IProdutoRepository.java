package org.example.repository;

import org.example.domain.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IProdutoRepository extends MongoRepository<Produto, String> {
}
