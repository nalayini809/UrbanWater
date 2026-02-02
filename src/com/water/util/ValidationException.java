package com.water.util;

public class ValidationException extends Exception {
    public String toString() {
        return "Validation Error: Invalid or missing input data";
    }
}
