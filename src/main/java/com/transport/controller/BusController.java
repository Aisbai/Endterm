package com.transport.controller;

import com.transport.model.Bus;
import com.transport.service.BusService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/buses")
@RequiredArgsConstructor
@Slf4j
public class BusController {
    
    private final BusService busService;
    
    @PostMapping
    public ResponseEntity<Bus> createBus(@Valid @RequestBody Bus bus) {
        log.info("REST request to create bus: {}", bus);
        Bus createdBus = busService.createBus(bus);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBus);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Bus> updateBus(@PathVariable String id, @Valid @RequestBody Bus bus) {
        log.info("REST request to update bus with ID {}: {}", id, bus);
        Bus updatedBus = busService.updateBus(id, bus);
        return ResponseEntity.ok(updatedBus);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable String id) {
        log.info("REST request to get bus by ID: {}", id);
        Bus bus = busService.getBusById(id);
        return ResponseEntity.ok(bus);
    }
    
    @GetMapping
    public ResponseEntity<List<Bus>> getAllBuses() {
        log.info("REST request to get all buses");
        List<Bus> buses = busService.getAllBuses();
        return ResponseEntity.ok(buses);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Bus>> getActiveBuses() {
        log.info("REST request to get active buses");
        List<Bus> buses = busService.getActiveBuses();
        return ResponseEntity.ok(buses);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Bus>> searchBusesByDriverName(@RequestParam String driverName) {
        log.info("REST request to search buses by driver name: {}", driverName);
        List<Bus> buses = busService.searchBusesByDriverName(driverName);
        return ResponseEntity.ok(buses);
    }
    
    @GetMapping("/filter/capacity")
    public ResponseEntity<List<Bus>> filterBusesByCapacity(@RequestParam int minCapacity) {
        log.info("REST request to filter buses by min capacity: {}", minCapacity);
        List<Bus> buses = busService.filterBusesByCapacity(minCapacity);
        return ResponseEntity.ok(buses);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBus(@PathVariable String id) {
        log.info("REST request to delete bus with ID: {}", id);
        busService.deleteBus(id);
        return ResponseEntity.ok(Map.of("message", "Bus deleted successfully"));
    }
    
    @GetMapping("/check/bus-number/{busNumber}")
    public ResponseEntity<Map<String, Boolean>> checkBusNumberExists(@PathVariable String busNumber) {
        log.info("REST request to check if bus number exists: {}", busNumber);
        boolean exists = busService.existsByBusNumber(busNumber);
        return ResponseEntity.ok(Map.of("exists", exists));
    }
    
    @GetMapping("/check/license-plate/{licensePlate}")
    public ResponseEntity<Map<String, Boolean>> checkLicensePlateExists(@PathVariable String licensePlate) {
        log.info("REST request to check if license plate exists: {}", licensePlate);
        boolean exists = busService.existsByLicensePlate(licensePlate);
        return ResponseEntity.ok(Map.of("exists", exists));
    }
}