package com.busreservation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.busreservation.model.Passenger;
import com.busreservation.util.DBConnection;

public class PassengerDAO {

    public void addPassenger(Passenger passenger) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "insert into passenger values(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, passenger.getPassengerId());
            ps.setString(2, passenger.getName());

            ps.executeUpdate();

            System.out.println("Passenger Added");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}