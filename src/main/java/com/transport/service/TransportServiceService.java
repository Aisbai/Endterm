package com.transport.service;

import com.transport.model.TransportService;
import java.time.LocalDateTime;
import java.util.List;

public interface TransportServiceService {
    TransportService createTransportService(TransportService transportService);
    TransportService updateTransportService(String id, TransportService transportService);
    TransportService getTransportServiceById(String id);
    List<TransportService> getAllTransportServices();
    List<TransportService> getActiveTransportServices();
    List<TransportService> searchBySourceAndDestination(String source, String destination);
    List<TransportService> filterByPriceRange(double minPrice, double maxPrice);
    List<TransportService> filterByAvailableSeats(int minSeats);
    List<TransportService> getUpcomingServices(LocalDateTime fromDate);
    boolean bookTicket(String serviceId, String passengerId);
    void cancelService(String id);
    void deleteTransportService(String id);
}