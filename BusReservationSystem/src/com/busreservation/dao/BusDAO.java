package com.busreservation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.busreservation.model.Bus;
import com.busreservation.util.DBConnection;

public class BusDAO {

    public void addBus(Bus bus) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "insert into bus values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bus.getBusId());
            ps.setString(2, bus.getBusName());
            ps.setInt(3, bus.getTotalSeats());

            ps.executeUpdate();

            System.out.println("Bus Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBus() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "select * from bus";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("bus_id") + " "
                        + rs.getString("bus_name") + " "
                        + rs.getInt("total_seats"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}