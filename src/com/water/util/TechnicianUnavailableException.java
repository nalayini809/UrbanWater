package com.water.util;

public class TechnicianUnavailableException extends Exception {
    public String toString() {
        return "Technician is unavailable or overloaded";
    }
}
