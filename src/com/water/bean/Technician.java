package com.water.bean;

public class Technician {
    private String technicianID;
    private String fullName;
    private String specialization;
    private String availability;
    private int activeAssignments;
    public String getTechnicianID() {
        return technicianID;
    }
    public void setTechnicianID(String technicianID) {
        this.technicianID = technicianID;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public String getAvailability() {
        return availability;
    }
    public void setAvailability(String availability) {
        this.availability = availability;
    }
    public int getActiveAssignments() {
        return activeAssignments;
    }
    public void setActiveAssignments(int activeAssignments) {
        this.activeAssignments = activeAssignments;
    }
}
