package com.airportmanagement.service;

import com.airportmanagement.dao.GateDAO;
import com.airportmanagement.dao.TerminalDAO;
import com.airportmanagement.dao.impl.GateDAOImpl;
import com.airportmanagement.dao.impl.TerminalDAOImpl;
import com.airportmanagement.model.Terminal;

import java.util.List;

public class TerminalService {
    private TerminalDAO terminalDAO;
    private GateDAO gateDAO;
    
    public TerminalService() {
        this.terminalDAO = new TerminalDAOImpl();
        this.gateDAO = new GateDAOImpl();
    }
    
    public Terminal createTerminal(String terminalName, int capacity, String status) {
        Terminal terminal = new Terminal(terminalName, capacity, status);
        return terminalDAO.create(terminal);
    }
    
    public Terminal updateTerminal(Terminal terminal) {
        return terminalDAO.update(terminal) ? terminal : null;
    }
    
    public Terminal getTerminalById(int terminalId) {
        return terminalDAO.findById(terminalId);
    }
    
    public List<Terminal> getAllTerminals() {
        return terminalDAO.findAll();
    }
}

