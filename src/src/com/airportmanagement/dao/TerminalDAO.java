package com.airportmanagement.dao;

import com.airportmanagement.model.Terminal;
import java.util.List;

public interface TerminalDAO {
    Terminal create(Terminal terminal);
    Terminal findById(int terminalId);
    List<Terminal> findAll();
    boolean update(Terminal terminal);
    boolean delete(int terminalId);
}

