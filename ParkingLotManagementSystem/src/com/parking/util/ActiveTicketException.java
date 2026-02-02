package com.parking.util;

public class ActiveTicketException extends Exception {
    @Override
    public String toString() {
        return "Cannot delete slot with active tickets";
    }
}
