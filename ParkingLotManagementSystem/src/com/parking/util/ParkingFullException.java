package com.parking.util;

public class ParkingFullException extends Exception {
    @Override
    public String toString() {
        return "Parking Slot is Full";
    }
}
