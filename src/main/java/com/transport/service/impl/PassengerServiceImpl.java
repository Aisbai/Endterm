package com.transport.service.impl;

import com.transport.model.Passenger;
import com.transport.repository.PassengerRepository;
import com.transport.service.PassengerService;
import com.transport.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PassengerServiceImpl implements PassengerService {
    
    private final PassengerRepository passengerRepository;
    
    @Override
    public Passenger createPassenger(Passenger passenger) {
        log.info("Creating new passenger: {}", passenger.getEmail());
        
        if (passengerRepository.findByEmail(passenger.getEmail()).isPresent()) {
            log.error("Passenger with email {} already exists", passenger.getEmail());
            throw new IllegalArgumentException("Email already exists");
        }
        
        passenger.setRegistrationDate(LocalDateTime.now());
        passenger.setTicketNumber("TICK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        
        Passenger savedPassenger = passengerRepository.save(passenger);
        log.info("Passenger created successfully with ID: {}", savedPassenger.getId());
        return savedPassenger;
    }
    
    @Override
    public Passenger updatePassenger(String id, Passenger passenger) {
        log.info("Updating passenger with ID: {}", id);
        
        Passenger existingPassenger = passengerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Passenger not found with ID: {}", id);
                    return new ResourceNotFoundException("Passenger not found with id: " + id);
                });
        
        if (StringUtils.hasText(passenger.getFirstName())) {
            existingPassenger.setFirstName(passenger.getFirstName());
        }
        if (StringUtils.hasText(passenger.getLastName())) {
            existingPassenger.setLastName(passenger.getLastName());
        }
        if (StringUtils.hasText(passenger.getEmail()) && 
            !passenger.getEmail().equals(existingPassenger.getEmail())) {
            if (passengerRepository.findByEmail(passenger.getEmail()).isPresent()) {
                log.error("Email {} already exists", passenger.getEmail());
                throw new IllegalArgumentException("Email already exists");
            }
            existingPassenger.setEmail(passenger.getEmail());
        }
        if (StringUtils.hasText(passenger.getPhoneNumber())) {
            existingPassenger.setPhoneNumber(passenger.getPhoneNumber());
        }
        if (passenger.getAge() != null) {
            existingPassenger.setAge(passenger.getAge());
        }
        
        Passenger updatedPassenger = passengerRepository.save(existingPassenger);
        log.info("Passenger updated successfully: {}", updatedPassenger.getId());
        return updatedPassenger;
    }
    
    @Override
    public Passenger getPassengerById(String id) {
        log.info("Fetching passenger with ID: {}", id);
        return passengerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Passenger not found with ID: {}", id);
                    return new ResourceNotFoundException("Passenger not found with id: " + id);
                });
    }
    
    @Override
    public List<Passenger> getAllPassengers(String sortBy, String order) {
        log.info("Fetching all passengers with sort: {} {}", sortBy, order);
        
        if ("lastName".equals(sortBy) && "asc".equals(order)) {
            return passengerRepository.findAllByOrderByLastNameAsc();
        } else if ("age".equals(sortBy) && "desc".equals(order)) {
            return passengerRepository.findAllByOrderByAgeDesc();
        }
        
        return passengerRepository.findAll();
    }
    
    @Override
    public List<Passenger> searchPassengersByName(String name) {
        log.info("Searching passengers by name: {}", name);
        List<Passenger> byFirstName = passengerRepository.findByFirstNameContainingIgnoreCase(name);
        List<Passenger> byLastName = passengerRepository.findByLastNameContainingIgnoreCase(name);
        byFirstName.addAll(byLastName);
        return byFirstName;
    }
    
    @Override
    public List<Passenger> filterPassengersByAgeRange(int minAge, int maxAge) {
        log.info("Filtering passengers by age range: {}-{}", minAge, maxAge);
        return passengerRepository.findByAgeBetween(minAge, maxAge);
    }
    
    @Override
    public void deletePassenger(String id) {
        log.info("Deleting passenger with ID: {}", id);
        
        if (!passengerRepository.existsById(id)) {
            log.error("Cannot delete. Passenger not found with ID: {}", id);
            throw new ResourceNotFoundException("Passenger not found with id: " + id);
        }
        
        passengerRepository.deleteById(id);
        log.info("Passenger deleted successfully: {}", id);
    }
    
    @Override
    public Passenger getPassengerByEmail(String email) {
        log.info("Fetching passenger by email: {}", email);
        return passengerRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Passenger not found with email: {}", email);
                    return new ResourceNotFoundException("Passenger not found with email: " + email);
                });
    }
}