package com.transport.service.impl;

import com.transport.model.Bus;
import com.transport.repository.BusRepository;
import com.transport.service.BusService;
import com.transport.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BusServiceImpl implements BusService {
    
    private final BusRepository busRepository;
    
    @Override
    public Bus createBus(Bus bus) {
        log.info("Creating new bus: {}", bus.getBusNumber());
        
        // Check for duplicate bus number
        if (busRepository.findByBusNumber(bus.getBusNumber()).isPresent()) {
            log.error("Bus with number {} already exists", bus.getBusNumber());
            throw new IllegalArgumentException("Bus number already exists");
        }
        
        // Check for duplicate license plate
        if (busRepository.findByLicensePlate(bus.getLicensePlate()).isPresent()) {
            log.error("Bus with license plate {} already exists", bus.getLicensePlate());
            throw new IllegalArgumentException("License plate already exists");
        }
        
        Bus savedBus = busRepository.save(bus);
        log.info("Bus created successfully with ID: {}", savedBus.getId());
        return savedBus;
    }
    
    @Override
    public Bus updateBus(String id, Bus bus) {
        log.info("Updating bus with ID: {}", id);
        
        Bus existingBus = busRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Bus not found with ID: {}", id);
                    return new ResourceNotFoundException("Bus not found with id: " + id);
                });
        
        // Update fields if provided
        if (StringUtils.hasText(bus.getBusNumber()) && 
            !bus.getBusNumber().equals(existingBus.getBusNumber())) {
            // Check if new bus number already exists
            Optional<Bus> busWithSameNumber = busRepository.findByBusNumber(bus.getBusNumber());
            if (busWithSameNumber.isPresent() && !busWithSameNumber.get().getId().equals(id)) {
                log.error("Bus number {} already exists", bus.getBusNumber());
                throw new IllegalArgumentException("Bus number already exists");
            }
            existingBus.setBusNumber(bus.getBusNumber());
        }
        
        if (StringUtils.hasText(bus.getLicensePlate()) && 
            !bus.getLicensePlate().equals(existingBus.getLicensePlate())) {
            // Check if new license plate already exists
            Optional<Bus> busWithSamePlate = busRepository.findByLicensePlate(bus.getLicensePlate());
            if (busWithSamePlate.isPresent() && !busWithSamePlate.get().getId().equals(id)) {
                log.error("License plate {} already exists", bus.getLicensePlate());
                throw new IllegalArgumentException("License plate already exists");
            }
            existingBus.setLicensePlate(bus.getLicensePlate());
        }
        
        if (bus.getCapacity() != null) {
            existingBus.setCapacity(bus.getCapacity());
        }
        
        if (StringUtils.hasText(bus.getModel())) {
            existingBus.setModel(bus.getModel());
        }
        
        if (StringUtils.hasText(bus.getDriverName())) {
            existingBus.setDriverName(bus.getDriverName());
        }
        
        if (bus.getIsActive() != null) {
            existingBus.setIsActive(bus.getIsActive());
        }
        
        Bus updatedBus = busRepository.save(existingBus);
        log.info("Bus updated successfully: {}", updatedBus.getId());
        return updatedBus;
    }
    
    @Override
    public Bus getBusById(String id) {
        log.info("Fetching bus with ID: {}", id);
        return busRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Bus not found with ID: {}", id);
                    return new ResourceNotFoundException("Bus not found with id: " + id);
                });
    }
    
    @Override
    public List<Bus> getAllBuses() {
        log.info("Fetching all buses");
        return busRepository.findAll();
    }
    
    @Override
    public List<Bus> getActiveBuses() {
        log.info("Fetching active buses");
        return busRepository.findByIsActive(true);
    }
    
    @Override
    public List<Bus> searchBusesByDriverName(String driverName) {
        log.info("Searching buses by driver name: {}", driverName);
        return busRepository.findByDriverNameContainingIgnoreCase(driverName);
    }
    
    @Override
    public List<Bus> filterBusesByCapacity(int minCapacity) {
        log.info("Filtering buses with minimum capacity: {}", minCapacity);
        return busRepository.findByCapacityGreaterThanEqual(minCapacity);
    }
    
    @Override
    public void deleteBus(String id) {
        log.info("Deleting bus with ID: {}", id);
        
        if (!busRepository.existsById(id)) {
            log.error("Cannot delete. Bus not found with ID: {}", id);
            throw new ResourceNotFoundException("Bus not found with id: " + id);
        }
        
        busRepository.deleteById(id);
        log.info("Bus deleted successfully: {}", id);
    }
    
    @Override
    public boolean existsByBusNumber(String busNumber) {
        return busRepository.findByBusNumber(busNumber).isPresent();
    }
    
    @Override
    public boolean existsByLicensePlate(String licensePlate) {
        return busRepository.findByLicensePlate(licensePlate).isPresent();
    }
}