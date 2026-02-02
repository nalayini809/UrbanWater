package com.water.bean;

public class Incident {
    private int incidentID;
    private String reporterName;
    private String zone;
    private String severity;
    private String description;
    private String status;
    public int getIncidentID() {
        return incidentID;
    }
    public void setIncidentID(int incidentID) {
        this.incidentID = incidentID;
    }
    public String getReporterName() {
        return reporterName;
    }
    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }
    public String getZone() {
        return zone;
    }
    public void setZone(String zone) {
        this.zone = zone;
    }
    public String getSeverity() {
        return severity;
    }
    public void setSeverity(String severity) {
        this.severity = severity;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
