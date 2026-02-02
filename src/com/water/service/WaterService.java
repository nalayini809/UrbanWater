package com.water.service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.water.bean.Incident;
import com.water.bean.Technician;
import com.water.dao.IncidentDAO;
import com.water.dao.TechnicianDAO;
import com.water.util.DBUtil;
import com.water.util.TechnicianUnavailableException;
import com.water.util.ValidationException;

public class WaterService {
    TechnicianDAO techDAO = new TechnicianDAO();
    IncidentDAO incDAO = new IncidentDAO();
    public boolean addNewTechnician(Technician t) throws Exception {
        if (t.getTechnicianID() == null || t.getFullName() == null)
            throw new ValidationException();
            t.setAvailability("AVAILABLE");
            t.setActiveAssignments(0);
        return techDAO.insertTechnician(t);
    }
    public boolean reportIncident(Incident i) throws Exception {
        if (i.getReporterName() == null || i.getZone() == null)
            throw new ValidationException();
        i.setStatus("REPORTED");
        return incDAO.insertIncident(i);
    }
    public boolean assignIncident(int incidentID, String techID) throws Exception {
        Incident inc = incDAO.findIncident(incidentID);
        Technician tech = techDAO.findTechnician(techID);
        if (inc == null || tech == null)
            throw new ValidationException();
        if (!tech.getAvailability().equals("AVAILABLE"))
            throw new TechnicianUnavailableException();
        Connection con = DBUtil.getDBConnection();
        try {
            PreparedStatement ps1 = con.prepareStatement("UPDATE INCIDENT_TBL SET STATUS='ASSIGNED', TECHNICIAN_ID=? WHERE INCIDENT_ID=?");
            ps1.setString(1, techID);
            ps1.setInt(2, incidentID);
            ps1.executeUpdate();
            PreparedStatement ps2 = con.prepareStatement("UPDATE TECHNICIAN_TBL SET ACTIVE_ASSIGNMENTS=ACTIVE_ASSIGNMENTS+1 WHERE TECHNICIAN_ID=?");
            ps2.setString(1, techID);
            ps2.executeUpdate();
            con.commit();
            return true;
        } catch (Exception e) {
            con.rollback();
            return false;
        } finally {
            con.close();
        }
    }
}
