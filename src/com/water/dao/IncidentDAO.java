package com.water.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.water.bean.Incident;
import com.water.util.DBUtil;

public class IncidentDAO {
    public boolean insertIncident(Incident i) throws Exception {
    	try {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO INCIDENT_TBL (INCIDENT_ID, REPORTER_NAME, ZONE, SEVERITY, DESCRIPTION, STATUS) VALUES (?,?,?,?,?,?)");
        ps.setInt(1, i.getIncidentID());
        ps.setString(2, i.getReporterName());
        ps.setString(3, i.getZone());
        ps.setString(4, i.getSeverity());
        ps.setString(5, i.getDescription());
        ps.setString(6, i.getStatus());
        int r = ps.executeUpdate();
        con.close();
        return r > 0;
    } catch (SQLException e) {
        return false;
    }
    } 
    public Incident findIncident(int id) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM INCIDENT_TBL WHERE INCIDENT_ID=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Incident i = null;
        if (rs.next()) {
            i = new Incident();
            i.setIncidentID(rs.getInt(1));
            i.setReporterName(rs.getString(2));
            i.setZone(rs.getString(3));
            i.setSeverity(rs.getString(4));
            i.setDescription(rs.getString(5));
            i.setStatus(rs.getString(6));
        }
        con.close();
        return i;
    }
    public List<Incident> viewAllIncidents() throws Exception {
        List<Incident> list = new ArrayList<>();
        Connection con = DBUtil.getDBConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM INCIDENT_TBL");
        while (rs.next()) {
            Incident i = new Incident();
            i.setIncidentID(rs.getInt(1));
            i.setReporterName(rs.getString(2));
            i.setZone(rs.getString(3));
            i.setSeverity(rs.getString(4));
            i.setDescription(rs.getString(5));
            i.setStatus(rs.getString(6));
            list.add(i);
        }
        con.close();
        return list;
    }
}
