package com.airportmanagement.dao;

import com.airportmanagement.model.Passenger;
import java.util.List;

public interface PassengerDAO {
    Passenger create(Passenger passenger);
    Passenger findById(int passengerId);
    Passenger findByEmail(String email);
    List<Passenger> findAll();
    boolean update(Passenger passenger);
    boolean delete(int passengerId);
}

