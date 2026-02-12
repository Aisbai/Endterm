package com.transport.config;

import com.transport.model.Bus;
import com.transport.model.Passenger;
import com.transport.model.TransportService;
import com.transport.repository.BusRepository;
import com.transport.repository.PassengerRepository;
import com.transport.repository.TransportServiceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.Arrays;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(
            BusRepository busRepository,
            PassengerRepository passengerRepository,
            TransportServiceRepository transportServiceRepository) {
        
        return args -> {
            log.info("Initializing database with sample data...");
            
            // Clear existing data
            busRepository.deleteAll();
            passengerRepository.deleteAll();
            transportServiceRepository.deleteAll();
            
            // Create sample buses
            Bus bus1 = Bus.builder()
                    .busNumber("BUS001")
                    .licensePlate("ABC-123")
                    .capacity(50)
                    .model("Volvo B9R")
                    .driverName("John Smith")
                    .isActive(true)
                    .build();
            
            Bus bus2 = Bus.builder()
                    .busNumber("BUS002")
                    .licensePlate("XYZ-789")
                    .capacity(40)
                    .model("Mercedes-Benz OC500")
                    .driverName("Maria Garcia")
                    .isActive(true)
                    .build();
            
            Bus bus3 = Bus.builder()
                    .busNumber("BUS003")
                    .licensePlate("DEF-456")
                    .capacity(60)
                    .model("Scania K-series")
                    .driverName("Robert Johnson")
                    .isActive(false)
                    .build();
            
            busRepository.saveAll(Arrays.asList(bus1, bus2, bus3));
            log.info("Created {} buses", busRepository.count());
            
            // Create sample passengers
            Passenger passenger1 = Passenger.builder()
                    .firstName("Alice")
                    .lastName("Johnson")
                    .email("alice@example.com")
                    .phoneNumber("+1234567890")
                    .age(28)
                    .ticketNumber("TICK001")
                    .registrationDate(LocalDateTime.now())
                    .build();
            
            Passenger passenger2 = Passenger.builder()
                    .firstName("Bob")
                    .lastName("Williams")
                    .email("bob@example.com")
                    .phoneNumber("+0987654321")
                    .age(35)
                    .ticketNumber("TICK002")
                    .registrationDate(LocalDateTime.now())
                    .build();
            
            Passenger passenger3 = Passenger.builder()
                    .firstName("Charlie")
                    .lastName("Brown")
                    .email("charlie@example.com")
                    .phoneNumber("+1122334455")
                    .age(22)
                    .ticketNumber("TICK003")
                    .registrationDate(LocalDateTime.now())
                    .build();
            
            passengerRepository.saveAll(Arrays.asList(passenger1, passenger2, passenger3));
            log.info("Created {} passengers", passengerRepository.count());
            
            // Create sample transport services
            TransportService service1 = TransportService.builder()
                    .serviceName("Morning Express")
                    .bus(bus1)
                    .departureTime(LocalDateTime.now().plusDays(1).withHour(8).withMinute(0))
                    .arrivalTime(LocalDateTime.now().plusDays(1).withHour(12).withMinute(0))
                    .source("New York")
                    .destination("Boston")
                    .price(49.99)
                    .availableSeats(48)
                    .passengers(Arrays.asList(passenger1))
                    .isActive(true)
                    .build();
            
            TransportService service2 = TransportService.builder()
                    .serviceName("Evening Shuttle")
                    .bus(bus2)
                    .departureTime(LocalDateTime.now().plusDays(2).withHour(18).withMinute(30))
                    .arrivalTime(LocalDateTime.now().plusDays(2).withHour(22).withMinute(0))
                    .source("Chicago")
                    .destination("Detroit")
                    .price(39.99)
                    .availableSeats(38)
                    .passengers(Arrays.asList(passenger2, passenger3))
                    .isActive(true)
                    .build();
            
            TransportService service3 = TransportService.builder()
                    .serviceName("Night Line")
                    .bus(bus3)
                    .departureTime(LocalDateTime.now().plusDays(3).withHour(23).withMinute(0))
                    .arrivalTime(LocalDateTime.now().plusDays(4).withHour(6).withMinute(0))
                    .source("Los Angeles")
                    .destination("San Francisco")
                    .price(69.99)
                    .availableSeats(58)
                    .passengers(Arrays.asList())
                    .isActive(false)
                    .build();
            
            transportServiceRepository.saveAll(Arrays.asList(service1, service2, service3));
            log.info("Created {} transport services", transportServiceRepository.count());
            
            log.info("✅ Database initialization completed successfully!");
        };
    }
}