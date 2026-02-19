package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Visitor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Spring Data MongoDB reactive repository for the Visitor entity.
 */
@SuppressWarnings("unused")
@Repository
public interface VisitorRepository extends ReactiveMongoRepository<Visitor, String> {
    Flux<Visitor> findAllBy(Pageable pageable);
}
