package com.parking.app;

import java.sql.Timestamp;
import java.util.Scanner;

import com.parking.service.ParkingService;

public class ParkingMain {

    private static ParkingService parkingService;

    public static void main(String[] args) {

        parkingService = new ParkingService();

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Parking Lot Management Console ---");

        try {
            boolean r = parkingService.parkVehicle(
                    "S001",
                    "KA01AB1234",
                    new Timestamp(System.currentTimeMillis())
            );

            System.out.println(r ? "PARKED" : "FAILED");

        } catch (Exception e) {
            System.out.println(e);
        }

        try {
            boolean r = parkingService.exitVehicle(
                    11001,
                    new Timestamp(System.currentTimeMillis())
            );

            System.out.println(r ? "EXITED" : "FAILED");

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
