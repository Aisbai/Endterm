package com.transport.controller;

import com.transport.model.Passenger;
import com.transport.service.PassengerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/passengers")
@RequiredArgsConstructor
@Slf4j
public class PassengerController {
    
    private final PassengerService passengerService;
    
    @PostMapping
    public ResponseEntity<Passenger> createPassenger(@Valid @RequestBody Passenger passenger) {
        log.info("REST request to create passenger: {}", passenger);
        Passenger createdPassenger = passengerService.createPassenger(passenger);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPassenger);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Passenger> updatePassenger(@PathVariable String id, 
                                                     @Valid @RequestBody Passenger passenger) {
        log.info("REST request to update passenger with ID {}: {}", id, passenger);
        Passenger updatedPassenger = passengerService.updatePassenger(id, passenger);
        return ResponseEntity.ok(updatedPassenger);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassengerById(@PathVariable String id) {
        log.info("REST request to get passenger by ID: {}", id);
        Passenger passenger = passengerService.getPassengerById(id);
        return ResponseEntity.ok(passenger);
    }
    
    @GetMapping
    public ResponseEntity<List<Passenger>> getAllPassengers(
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String order) {
        
        log.info("REST request to get all passengers, sortBy: {}, order: {}", sortBy, order);
        List<Passenger> passengers = passengerService.getAllPassengers(sortBy, order);
        return ResponseEntity.ok(passengers);
    }
    
    @GetMapping("/search/name")
    public ResponseEntity<List<Passenger>> searchPassengersByName(@RequestParam String name) {
        log.info("REST request to search passengers by name: {}", name);
        List<Passenger> passengers = passengerService.searchPassengersByName(name);
        return ResponseEntity.ok(passengers);
    }
    
    @GetMapping("/filter/age")
    public ResponseEntity<List<Passenger>> filterPassengersByAgeRange(
            @RequestParam int minAge,
            @RequestParam int maxAge) {
        
        log.info("REST request to filter passengers by age range: {}-{}", minAge, maxAge);
        List<Passenger> passengers = passengerService.filterPassengersByAgeRange(minAge, maxAge);
        return ResponseEntity.ok(passengers);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePassenger(@PathVariable String id) {
        log.info("REST request to delete passenger with ID: {}", id);
        passengerService.deletePassenger(id);
        return ResponseEntity.ok(Map.of("message", "Passenger deleted successfully"));
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Passenger> getPassengerByEmail(@PathVariable String email) {
        log.info("REST request to get passenger by email: {}", email);
        Passenger passenger = passengerService.getPassengerByEmail(email);
        return ResponseEntity.ok(passenger);
    }
}