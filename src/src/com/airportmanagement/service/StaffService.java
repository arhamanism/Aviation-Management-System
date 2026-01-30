package com.airportmanagement.service;

import com.airportmanagement.dao.StaffDAO;
import com.airportmanagement.dao.impl.StaffDAOImpl;
import com.airportmanagement.model.Staff;
import com.airportmanagement.util.Validator;

import java.sql.Date;
import java.util.List;

public class StaffService {
    private StaffDAO staffDAO;
    
    public StaffService() {
        this.staffDAO = new StaffDAOImpl();
    }
    
    public Staff createStaff(String firstName, String lastName, String email, String phone,
                            String role, String employeeId, Date hireDate, String status) {
        if (!Validator.validateEmail(email)) {
            System.err.println("Invalid email format");
            return null;
        }
        if (staffDAO.findByEmployeeId(employeeId) != null) {
            System.err.println("Employee ID already exists");
            return null;
        }
        
        Staff staff = new Staff(firstName, lastName, email, phone, role, employeeId, hireDate, status);
        return staffDAO.create(staff);
    }
    
    public Staff updateStaff(Staff staff) {
        if (staffDAO.findById(staff.getStaffId()) == null) {
            System.err.println("Staff not found");
            return null;
        }
        if (!Validator.validateEmail(staff.getEmail())) {
            System.err.println("Invalid email format");
            return null;
        }
        return staffDAO.update(staff) ? staff : null;
    }
    
    public boolean deleteStaff(int staffId) {
        return staffDAO.delete(staffId);
    }
    
    public Staff getStaffById(int staffId) {
        return staffDAO.findById(staffId);
    }
    
    public Staff getStaffByEmployeeId(String employeeId) {
        return staffDAO.findByEmployeeId(employeeId);
    }
    
    public List<Staff> getStaffByRole(String role) {
        return staffDAO.findByRole(role);
    }
    
    public List<Staff> getAllStaff() {
        return staffDAO.findAll();
    }
}

