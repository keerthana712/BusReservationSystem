package com.busreservation.model;

public class Booking {

    private int bookingId;
    private int passengerId;
    private int busId;

    public Booking(){}

    public Booking(int bookingId, int passengerId, int busId) {
        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.busId = busId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }
}