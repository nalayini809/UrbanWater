package com.water.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.water.bean.Technician;
import com.water.util.DBUtil;

public class TechnicianDAO {
    public boolean insertTechnician(Technician t) throws Exception {
    	try {
            Connection con = DBUtil.getDBConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO TECHNICIAN_TBL VALUES (?,?,?,?,?)");
            ps.setString(1, t.getTechnicianID());
            ps.setString(2, t.getFullName());
            ps.setString(3, t.getSpecialization());
            ps.setString(4, t.getAvailability());
            ps.setInt(5, t.getActiveAssignments());
            int r = ps.executeUpdate();
            con.close();
            return r > 0;
        } catch (SQLException e) {
            return false;
        }
    }
    public Technician findTechnician(String id) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM TECHNICIAN_TBL WHERE TECHNICIAN_ID=?");
        ps.setString(1, id);
        ResultSet rs = ps.executeQuery();
        Technician t = null;
        if (rs.next()) {
            t = new Technician();
            t.setTechnicianID(rs.getString(1));
            t.setFullName(rs.getString(2));
            t.setSpecialization(rs.getString(3));
            t.setAvailability(rs.getString(4));
            t.setActiveAssignments(rs.getInt(5));
        }
        con.close();
        return t;
    }
    public List<Technician> viewAllTechnicians() throws Exception {
        List<Technician> list = new ArrayList<>();
        Connection con = DBUtil.getDBConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM TECHNICIAN_TBL");
        while (rs.next()) {
            Technician t = new Technician();
            t.setTechnicianID(rs.getString(1));
            t.setFullName(rs.getString(2));
            t.setSpecialization(rs.getString(3));
            t.setAvailability(rs.getString(4));
            t.setActiveAssignments(rs.getInt(5));
            list.add(t);
        }
        con.close();
        return list;
    }
}
