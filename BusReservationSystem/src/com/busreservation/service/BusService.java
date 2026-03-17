package com.busreservation.service;

import com.busreservation.dao.BusDAO;
import com.busreservation.model.Bus;

public class BusService {

    BusDAO dao = new BusDAO();

    public void addBus(Bus bus) {
        dao.addBus(bus);
    }

    public void viewBus() {
        dao.viewBus();
    }
}