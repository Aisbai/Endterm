package com.transport.repository;

import com.transport.model.Passenger;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PassengerRepository extends MongoRepository<Passenger, String> {
    Optional<Passenger> findByEmail(String email);
    Optional<Passenger> findByTicketNumber(String ticketNumber);
    List<Passenger> findByFirstNameContainingIgnoreCase(String firstName);
    List<Passenger> findByLastNameContainingIgnoreCase(String lastName);
    List<Passenger> findByAgeBetween(int minAge, int maxAge);
    List<Passenger> findAllByOrderByLastNameAsc();
    List<Passenger> findAllByOrderByAgeDesc();
}