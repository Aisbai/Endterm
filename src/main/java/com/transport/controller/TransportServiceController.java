package com.transport.controller;

import com.transport.model.TransportService;
import com.transport.service.TransportServiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/transport-services")
@RequiredArgsConstructor
@Slf4j
public class TransportServiceController {
    
    private final TransportServiceService transportServiceService;
    
    @PostMapping
    public ResponseEntity<TransportService> createTransportService(
            @Valid @RequestBody TransportService transportService) {
        
        log.info("REST request to create transport service: {}", transportService);
        TransportService createdService = transportServiceService.createTransportService(transportService);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdService);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TransportService> updateTransportService(
            @PathVariable String id,
            @Valid @RequestBody TransportService transportService) {
        
        log.info("REST request to update transport service with ID {}: {}", id, transportService);
        TransportService updatedService = transportServiceService.updateTransportService(id, transportService);
        return ResponseEntity.ok(updatedService);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TransportService> getTransportServiceById(@PathVariable String id) {
        log.info("REST request to get transport service by ID: {}", id);
        TransportService service = transportServiceService.getTransportServiceById(id);
        return ResponseEntity.ok(service);
    }
    
    @GetMapping
    public ResponseEntity<List<TransportService>> getAllTransportServices() {
        log.info("REST request to get all transport services");
        List<TransportService> services = transportServiceService.getAllTransportServices();
        return ResponseEntity.ok(services);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<TransportService>> getActiveTransportServices() {
        log.info("REST request to get active transport services");
        List<TransportService> services = transportServiceService.getActiveTransportServices();
        return ResponseEntity.ok(services);
    }
    
    @GetMapping("/search/route")
    public ResponseEntity<List<TransportService>> searchByRoute(
            @RequestParam String source,
            @RequestParam String destination) {
        
        log.info("REST request to search transport services from {} to {}", source, destination);
        List<TransportService> services = transportServiceService.searchBySourceAndDestination(source, destination);
        return ResponseEntity.ok(services);
    }
    
    @GetMapping("/filter/price")
    public ResponseEntity<List<TransportService>> filterByPriceRange(
            @RequestParam double minPrice,
            @RequestParam double maxPrice) {
        
        log.info("REST request to filter transport services by price range: {}-{}", minPrice, maxPrice);
        List<TransportService> services = transportServiceService.filterByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(services);
    }
    
    @GetMapping("/filter/seats")
    public ResponseEntity<List<TransportService>> filterByAvailableSeats(@RequestParam int minSeats) {
        log.info("REST request to filter transport services by min seats: {}", minSeats);
        List<TransportService> services = transportServiceService.filterByAvailableSeats(minSeats);
        return ResponseEntity.ok(services);
    }
    
    @GetMapping("/upcoming")
    public ResponseEntity<List<TransportService>> getUpcomingServices(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) 
            LocalDateTime fromDate) {
        
        if (fromDate == null) {
            fromDate = LocalDateTime.now();
        }
        
        log.info("REST request to get upcoming transport services from: {}", fromDate);
        List<TransportService> services = transportServiceService.getUpcomingServices(fromDate);
        return ResponseEntity.ok(services);
    }
    
    @PostMapping("/{serviceId}/book/{passengerId}")
    public ResponseEntity<Map<String, String>> bookTicket(
            @PathVariable String serviceId,
            @PathVariable String passengerId) {
        
        log.info("REST request to book ticket for service {} by passenger {}", serviceId, passengerId);
        boolean success = transportServiceService.bookTicket(serviceId, passengerId);
        
        if (success) {
            return ResponseEntity.ok(Map.of("message", "Ticket booked successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "No available seats"));
        }
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Map<String, String>> cancelService(@PathVariable String id) {
        log.info("REST request to cancel transport service: {}", id);
        transportServiceService.cancelService(id);
        return ResponseEntity.ok(Map.of("message", "Transport service cancelled successfully"));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteTransportService(@PathVariable String id) {
        log.info("REST request to delete transport service: {}", id);
        transportServiceService.deleteTransportService(id);
        return ResponseEntity.ok(Map.of("message", "Transport service deleted successfully"));
    }
}