package com.airportmanagement.service;

import com.airportmanagement.dao.SecurityLogDAO;
import com.airportmanagement.dao.impl.SecurityLogDAOImpl;
import com.airportmanagement.model.SecurityLog;

import java.util.List;

public class SecurityLogService {
    private SecurityLogDAO securityLogDAO;
    
    public SecurityLogService() {
        this.securityLogDAO = new SecurityLogDAOImpl();
    }
    
    public SecurityLog logSecurityCheck(Integer passengerId, Integer staffId, String clearanceType,
                                       String clearanceStatus, String notes) {
        SecurityLog log = new SecurityLog(passengerId, staffId, clearanceType, clearanceStatus, notes);
        return securityLogDAO.create(log);
    }
    
    public List<SecurityLog> getSecurityLogs() {
        return securityLogDAO.findAll();
    }
    
    public List<SecurityLog> getSecurityLogsByPassenger(int passengerId) {
        return securityLogDAO.findByPassengerId(passengerId);
    }
    
    public boolean updateClearance(int logId, String status) {
        SecurityLog log = securityLogDAO.findById(logId);
        if (log == null) {
            return false;
        }
        log.setClearanceStatus(status);
        return securityLogDAO.update(log);
    }
}

