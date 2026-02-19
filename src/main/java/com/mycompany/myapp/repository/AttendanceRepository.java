package com.mycompany.myapp.repository;

import com.mycompany.myapp.domain.Attendance;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data MongoDB reactive repository for the Attendance entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AttendanceRepository extends ReactiveMongoRepository<Attendance, String> {}
