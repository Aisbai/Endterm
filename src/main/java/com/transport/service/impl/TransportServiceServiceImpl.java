package com.transport.service.impl;

import com.transport.model.Passenger;
import com.transport.model.TransportService;
import com.transport.repository.PassengerRepository;
import com.transport.repository.TransportServiceRepository;
import com.transport.service.TransportServiceService;
import com.transport.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransportServiceServiceImpl implements TransportServiceService {
    
    private final TransportServiceRepository transportServiceRepository;
    private final PassengerRepository passengerRepository;
    
    @Override
    public TransportService createTransportService(TransportService transportService) {
        log.info("Creating new transport service: {}", transportService.getServiceName());
        
        if (transportService.getPassengers() == null) {
            transportService.setPassengers(new ArrayList<>());
        }
        
        TransportService savedService = transportServiceRepository.save(transportService);
        log.info("Transport service created successfully with ID: {}", savedService.getId());
        return savedService;
    }
    
    @Override
    public TransportService updateTransportService(String id, TransportService transportService) {
        log.info("Updating transport service with ID: {}", id);
        
        TransportService existingService = transportServiceRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Transport service not found with ID: {}", id);
                    return new ResourceNotFoundException("Transport service not found with id: " + id);
                });
        
        if (StringUtils.hasText(transportService.getServiceName())) {
            existingService.setServiceName(transportService.getServiceName());
        }
        if (transportService.getBus() != null) {
            existingService.setBus(transportService.getBus());
        }
        if (transportService.getDepartureTime() != null) {
            existingService.setDepartureTime(transportService.getDepartureTime());
        }
        if (transportService.getArrivalTime() != null) {
            existingService.setArrivalTime(transportService.getArrivalTime());
        }
        if (StringUtils.hasText(transportService.getSource())) {
            existingService.setSource(transportService.getSource());
        }
        if (StringUtils.hasText(transportService.getDestination())) {
            existingService.setDestination(transportService.getDestination());
        }
        if (transportService.getPrice() != null) {
            existingService.setPrice(transportService.getPrice());
        }
        if (transportService.getAvailableSeats() != null) {
            existingService.setAvailableSeats(transportService.getAvailableSeats());
        }
        if (transportService.getIsActive() != null) {
            existingService.setIsActive(transportService.getIsActive());
        }
        
        TransportService updatedService = transportServiceRepository.save(existingService);
        log.info("Transport service updated successfully: {}", updatedService.getId());
        return updatedService;
    }
    
    @Override
    public TransportService getTransportServiceById(String id) {
        log.info("Fetching transport service with ID: {}", id);
        return transportServiceRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Transport service not found with ID: {}", id);
                    return new ResourceNotFoundException("Transport service not found with id: " + id);
                });
    }
    
    @Override
    public List<TransportService> getAllTransportServices() {
        log.info("Fetching all transport services");
        return transportServiceRepository.findAll();
    }
    
    @Override
    public List<TransportService> getActiveTransportServices() {
        log.info("Fetching active transport services");
        return transportServiceRepository.findByIsActive(true);
    }
    
    @Override
    public List<TransportService> searchBySourceAndDestination(String source, String destination) {
        log.info("Searching transport services from {} to {}", source, destination);
        return transportServiceRepository.findBySourceAndDestination(source, destination);
    }
    
    @Override
    public List<TransportService> filterByPriceRange(double minPrice, double maxPrice) {
        log.info("Filtering transport services by price range: {}-{}", minPrice, maxPrice);
        return transportServiceRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    @Override
    public List<TransportService> filterByAvailableSeats(int minSeats) {
        log.info("Filtering transport services by min seats: {}", minSeats);
        return transportServiceRepository.findByAvailableSeatsGreaterThan(minSeats);
    }
    
    @Override
    public List<TransportService> getUpcomingServices(LocalDateTime fromDate) {
        log.info("Fetching upcoming services from: {}", fromDate);
        return transportServiceRepository.findAll().stream()
                .filter(service -> service.getDepartureTime().isAfter(fromDate))
                .toList();
    }
    
    @Override
    public boolean bookTicket(String serviceId, String passengerId) {
        log.info("Booking ticket for service {} by passenger {}", serviceId, passengerId);
        
        TransportService service = getTransportServiceById(serviceId);
        Passenger passenger = passengerRepository.findById(passengerId)
                .orElseThrow(() -> new ResourceNotFoundException("Passenger not found with id: " + passengerId));
        
        if (service.getAvailableSeats() > 0) {
            if (service.getPassengers() == null) {
                service.setPassengers(new ArrayList<>());
            }
            service.getPassengers().add(passenger);
            service.setAvailableSeats(service.getAvailableSeats() - 1);
            transportServiceRepository.save(service);
            log.info("Ticket booked successfully");
            return true;
        }
        
        log.warn("No available seats for service: {}", serviceId);
        return false;
    }
    
    @Override
    public void cancelService(String id) {
        log.info("Cancelling transport service: {}", id);
        
        TransportService service = getTransportServiceById(id);
        service.setIsActive(false);
        transportServiceRepository.save(service);
        log.info("Transport service cancelled: {}", id);
    }
    
    @Override
    public void deleteTransportService(String id) {
        log.info("Deleting transport service with ID: {}", id);
        
        if (!transportServiceRepository.existsById(id)) {
            log.error("Cannot delete. Transport service not found with ID: {}", id);
            throw new ResourceNotFoundException("Transport service not found with id: " + id);
        }
        
        transportServiceRepository.deleteById(id);
        log.info("Transport service deleted successfully: {}", id);
    }
}