package com.busreservation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.busreservation.model.Booking;
import com.busreservation.util.DBConnection;

public class BookingDAO {

    public void bookBus(Booking booking) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "insert into booking values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, booking.getBookingId());
            ps.setInt(2, booking.getPassengerId());
            ps.setInt(3, booking.getBusId());

            ps.executeUpdate();

            System.out.println("Bus Booked Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}