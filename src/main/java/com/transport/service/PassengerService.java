package com.transport.service;

import com.transport.model.Passenger;
import java.util.List;

public interface PassengerService {
    Passenger createPassenger(Passenger passenger);
    Passenger updatePassenger(String id, Passenger passenger);
    Passenger getPassengerById(String id);
    List<Passenger> getAllPassengers(String sortBy, String order);
    List<Passenger> searchPassengersByName(String name);
    List<Passenger> filterPassengersByAgeRange(int minAge, int maxAge);
    void deletePassenger(String id);
    Passenger getPassengerByEmail(String email);
}