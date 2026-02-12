package com.transport.repository;

import com.transport.model.TransportService;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransportServiceRepository extends MongoRepository<TransportService, String> {
    List<TransportService> findBySourceAndDestination(String source, String destination);
    List<TransportService> findByDepartureTimeBetween(LocalDateTime start, LocalDateTime end);
    List<TransportService> findByPriceBetween(double minPrice, double maxPrice);
    List<TransportService> findByAvailableSeatsGreaterThan(int seats);
    List<TransportService> findByIsActive(boolean isActive);
    List<TransportService> findBySourceAndDestinationAndDepartureTimeAfter(
            String source, String destination, LocalDateTime departureTime);
}