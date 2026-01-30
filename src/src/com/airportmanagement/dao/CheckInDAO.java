package com.airportmanagement.dao;

import com.airportmanagement.model.CheckIn;
import java.util.List;

public interface CheckInDAO {
    CheckIn create(CheckIn checkIn);
    CheckIn findById(int checkInId);
    CheckIn findByBookingId(int bookingId);
    List<CheckIn> findAll();
    boolean update(CheckIn checkIn);
    boolean delete(int checkInId);
}

