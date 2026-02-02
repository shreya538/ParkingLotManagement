package com.parking.service;

import java.sql.Timestamp;

import com.parking.bean.Slot;
import com.parking.bean.Ticket;
import com.parking.dao.SlotDAO;
import com.parking.dao.TicketDAO;
import com.parking.util.ParkingFullException;

public class ParkingService {

    SlotDAO slotDAO = new SlotDAO();
    TicketDAO ticketDAO = new TicketDAO();

    public boolean parkVehicle(String slotID, String vehicleNumber, Timestamp entryTime)
            throws Exception {

        Slot slot = slotDAO.findSlot(slotID);

        if (slot.getOccupiedCount() >= slot.getCapacity()) {
            throw new ParkingFullException();
        }

        Ticket ticket = new Ticket();
        ticket.setTicketID(ticketDAO.generateTicketID());
        ticket.setSlotID(slotID);
        ticket.setVehicleNumber(vehicleNumber);
        ticket.setEntryTime(entryTime);

        ticketDAO.recordTicket(ticket);

        slotDAO.updateOccupiedCount(slotID, slot.getOccupiedCount() + 1);

        return true;
    }

    public boolean exitVehicle(int ticketID, Timestamp exitTime) throws Exception {

        ticketDAO.closeTicket(ticketID, 50.0, exitTime);

        return true;
    }
}
