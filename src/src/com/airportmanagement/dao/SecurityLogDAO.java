package com.airportmanagement.dao;

import com.airportmanagement.model.SecurityLog;
import java.util.List;

public interface SecurityLogDAO {
    SecurityLog create(SecurityLog securityLog);
    SecurityLog findById(int logId);
    List<SecurityLog> findAll();
    List<SecurityLog> findByPassengerId(int passengerId);
    List<SecurityLog> findByStaffId(int staffId);
    boolean update(SecurityLog securityLog);
    boolean delete(int logId);
}

