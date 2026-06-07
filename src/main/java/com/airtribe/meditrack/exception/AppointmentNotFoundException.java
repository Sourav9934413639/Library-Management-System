package com.airtribe.meditrack.exception;

public class AppointmentNotFoundException extends RuntimeException {
    public AppointmentNotFoundException(String appointmentId) {
        super("Appointment not found: " + appointmentId);
    }

    public AppointmentNotFoundException(String appointmentId, Throwable cause) {
        super("Appointment not found: " + appointmentId, cause);
    }
}
