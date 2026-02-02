package com.parking.dao;

import java.sql.*;

import com.parking.bean.Ticket;
import com.parking.util.DBUtil;

public class TicketDAO {

    public int generateTicketID() {
        return (int)(Math.random() * 100000);
    }

    public boolean recordTicket(Ticket ticket) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO TICKET_TBL VALUES(?,?,?,?,?,?,?)");

        ps.setInt(1, ticket.getTicketID());
        ps.setString(2, ticket.getSlotID());
        ps.setString(3, ticket.getVehicleNumber());
        ps.setTimestamp(4, ticket.getEntryTime());
        ps.setTimestamp(5, null);
        ps.setDouble(6, 0.0);
        ps.setString(7, "ACTIVE");

        int i = ps.executeUpdate();

        return i > 0;
    }

    public boolean closeTicket(int ticketID, double charges, Timestamp exitTime) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE TICKET_TBL SET EXIT_TIME=?, CHARGES=?, STATUS='CLOSED' WHERE TICKET_ID=?");

        ps.setTimestamp(1, exitTime);
        ps.setDouble(2, charges);
        ps.setInt(3, ticketID);

        int i = ps.executeUpdate();

        return i > 0;
    }
}
