package com.airportmanagement.dao;

import com.airportmanagement.model.Staff;
import java.util.List;

public interface StaffDAO {
    Staff create(Staff staff);
    Staff findById(int staffId);
    Staff findByEmployeeId(String employeeId);
    List<Staff> findAll();
    List<Staff> findByRole(String role);
    boolean update(Staff staff);
    boolean delete(int staffId);
}

