package org.pm.consultationservice.exception;

public class AppointmentNotFoundException extends RuntimeException{
    public AppointmentNotFoundException(String msg, Long appointmentId){
        super(msg);
    }
}
