package com.busreservation.ui;

import java.util.Scanner;

import com.busreservation.model.*;
import com.busreservation.service.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BusService busService = new BusService();
        PassengerService passengerService = new PassengerService();
        BookingService bookingService = new BookingService();

        while (true) {

            System.out.println("1 Add Bus");
            System.out.println("2 View Bus");
            System.out.println("3 Book Bus");
            System.out.println("4 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Bus ID");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Bus Name");
                    String name = sc.nextLine();

                    System.out.println("Enter Seats");
                    int seats = sc.nextInt();

                    Bus bus = new Bus(id, name, seats);

                    busService.addBus(bus);

                    break;

                case 2:

                    busService.viewBus();

                    break;

                case 3:

                    System.out.println("Passenger ID");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Passenger Name");
                    String pname = sc.nextLine();

                    Passenger p = new Passenger(pid, pname);

                    passengerService.addPassenger(p);

                    System.out.println("Booking ID");
                    int bid = sc.nextInt();

                    System.out.println("Bus ID");
                    int busid = sc.nextInt();

                    Booking booking = new Booking(bid, pid, busid);

                    bookingService.bookBus(booking);

                    break;

                case 4:
                    System.exit(0);

            }

        }

    }

}