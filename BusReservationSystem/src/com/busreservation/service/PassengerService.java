package com.busreservation.service;

import com.busreservation.dao.PassengerDAO;
import com.busreservation.model.Passenger;

public class PassengerService {

    PassengerDAO dao = new PassengerDAO();

    public void addPassenger(Passenger p) {
        dao.addPassenger(p);
    }

}