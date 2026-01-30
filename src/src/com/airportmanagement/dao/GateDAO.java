package com.airportmanagement.dao;

import com.airportmanagement.model.Gate;
import java.util.List;

public interface GateDAO {
    Gate create(Gate gate);
    Gate findById(int gateId);
    List<Gate> findAll();
    List<Gate> findByTerminalId(int terminalId);
    boolean update(Gate gate);
    boolean delete(int gateId);
}

