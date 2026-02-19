package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Room;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Spring Data MongoDB reactive repository for the Room entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RoomRepository extends ReactiveMongoRepository<Room, String> {
    Flux<Room> findAllBy(Pageable pageable);
}
