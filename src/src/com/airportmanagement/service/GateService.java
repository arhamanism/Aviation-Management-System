package com.airportmanagement.service;

import com.airportmanagement.dao.GateDAO;
import com.airportmanagement.dao.impl.GateDAOImpl;
import com.airportmanagement.model.Gate;

import java.util.List;

public class GateService {
    private GateDAO gateDAO;
    
    public GateService() {
        this.gateDAO = new GateDAOImpl();
    }
    
    public Gate createGate(String gateNumber, int terminalId, String status) {
        Gate gate = new Gate(gateNumber, terminalId, status);
        return gateDAO.create(gate);
    }
    
    public Gate updateGateStatus(int gateId, String status) {
        Gate gate = gateDAO.findById(gateId);
        if (gate == null) {
            return null;
        }
        gate.setStatus(status);
        return gateDAO.update(gate) ? gate : null;
    }
    
    public List<Gate> getGatesByTerminal(int terminalId) {
        return gateDAO.findByTerminalId(terminalId);
    }
    
    public Gate getGateById(int gateId) {
        return gateDAO.findById(gateId);
    }
    
    public List<Gate> getAllGates() {
        return gateDAO.findAll();
    }
}

