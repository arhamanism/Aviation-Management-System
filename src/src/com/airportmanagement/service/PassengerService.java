package com.airportmanagement.service;

import com.airportmanagement.dao.PassengerDAO;
import com.airportmanagement.dao.impl.PassengerDAOImpl;
import com.airportmanagement.model.Passenger;
import com.airportmanagement.util.Validator;

import java.sql.Date;
import java.util.List;

public class PassengerService {
    private PassengerDAO passengerDAO;
    
    public PassengerService() {
        this.passengerDAO = new PassengerDAOImpl();
    }
    
    public Passenger createPassenger(String firstName, String lastName, String email,
                                    String phone, String passportNumber, Date dateOfBirth) {
        if (!Validator.validateEmail(email)) {
            System.err.println("Invalid email format");
            return null;
        }
        if (phone != null && !phone.isEmpty() && !Validator.validatePhone(phone)) {
            System.err.println("Invalid phone format");
            return null;
        }
        if (passengerDAO.findByEmail(email) != null) {
            System.err.println("Email already exists");
            return null;
        }
        
        Passenger passenger = new Passenger(firstName, lastName, email, phone, passportNumber, dateOfBirth);
        return passengerDAO.create(passenger);
    }
    
    public Passenger updatePassenger(Passenger passenger) {
        if (passengerDAO.findById(passenger.getPassengerId()) == null) {
            System.err.println("Passenger not found");
            return null;
        }
        if (!Validator.validateEmail(passenger.getEmail())) {
            System.err.println("Invalid email format");
            return null;
        }
        return passengerDAO.update(passenger) ? passenger : null;
    }
    
    public boolean deletePassenger(int passengerId) {
        return passengerDAO.delete(passengerId);
    }
    
    public Passenger getPassengerById(int passengerId) {
        return passengerDAO.findById(passengerId);
    }
    
    public Passenger getPassengerByEmail(String email) {
        return passengerDAO.findByEmail(email);
    }
    
    public List<Passenger> getAllPassengers() {
        return passengerDAO.findAll();
    }
}

