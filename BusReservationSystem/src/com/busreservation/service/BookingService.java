package com.busreservation.service;

import com.busreservation.dao.BookingDAO;
import com.busreservation.model.Booking;

public class BookingService {

    BookingDAO dao = new BookingDAO();

    public void bookBus(Booking b) {
        dao.bookBus(b);
    }

}