package com.transport.repository;

import com.transport.model.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends MongoRepository<Bus, String> {
    Optional<Bus> findByBusNumber(String busNumber);
    Optional<Bus> findByLicensePlate(String licensePlate);
    List<Bus> findByIsActive(boolean isActive);
    List<Bus> findByCapacityGreaterThanEqual(int capacity);
    List<Bus> findByDriverNameContainingIgnoreCase(String driverName);
    List<Bus> findByModel(String model);
}