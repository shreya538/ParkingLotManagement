package com.parking.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.parking.bean.Slot;
import com.parking.util.DBUtil;

public class SlotDAO {

    public Slot findSlot(String slotID) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM SLOT_TBL WHERE SLOT_ID=?");

        ps.setString(1, slotID);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Slot s = new Slot();
            s.setSlotID(rs.getString(1));
            s.setSlotType(rs.getString(2));
            s.setCapacity(rs.getInt(3));
            s.setOccupiedCount(rs.getInt(4));
            s.setStatus(rs.getString(5));
            return s;
        }

        return null;
    }

    public List<Slot> viewAllSlots() throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps =
            con.prepareStatement("SELECT * FROM SLOT_TBL");

        ResultSet rs = ps.executeQuery();

        List<Slot> list = new ArrayList<>();

        while (rs.next()) {
            Slot s = new Slot();
            s.setSlotID(rs.getString(1));
            s.setSlotType(rs.getString(2));
            s.setCapacity(rs.getInt(3));
            s.setOccupiedCount(rs.getInt(4));
            s.setStatus(rs.getString(5));
            list.add(s);
        }

        return list;
    }

    public boolean insertSlot(Slot slot) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO SLOT_TBL VALUES(?,?,?,?,?)");

        ps.setString(1, slot.getSlotID());
        ps.setString(2, slot.getSlotType());
        ps.setInt(3, slot.getCapacity());
        ps.setInt(4, slot.getOccupiedCount());
        ps.setString(5, slot.getStatus());

        int i = ps.executeUpdate();

        return i > 0;
    }

    public boolean updateOccupiedCount(String slotID, int newCount) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE SLOT_TBL SET OCCUPIED_COUNT=? WHERE SLOT_ID=?");

        ps.setInt(1, newCount);
        ps.setString(2, slotID);

        int i = ps.executeUpdate();

        return i > 0;
    }

    public boolean deleteSlot(String slotID) throws Exception {

        Connection con = DBUtil.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM SLOT_TBL WHERE SLOT_ID=?");

        ps.setString(1, slotID);

        int i = ps.executeUpdate();

        return i > 0;
    }
}
