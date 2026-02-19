package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Complaint;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Spring Data MongoDB reactive repository for the Complaint entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ComplaintRepository extends ReactiveMongoRepository<Complaint, String> {
    Flux<Complaint> findAllBy(Pageable pageable);
}
