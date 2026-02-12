package com.transport.service;

import com.transport.model.Bus;
import java.util.List;

public interface BusService {
    // SOLID: Interface Segregation Principle
    Bus createBus(Bus bus);
    Bus updateBus(String id, Bus bus);
    Bus getBusById(String id);
    List<Bus> getAllBuses();
    List<Bus> getActiveBuses();
    List<Bus> searchBusesByDriverName(String driverName);
    List<Bus> filterBusesByCapacity(int minCapacity);
    void deleteBus(String id);
    boolean existsByBusNumber(String busNumber);
    boolean existsByLicensePlate(String licensePlate);
}