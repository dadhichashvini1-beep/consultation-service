package org.pm.consultationservice.exception;

public class DoctorNotFoundException extends RuntimeException {
    public DoctorNotFoundException(String msg, Long doctorId){
        super(msg);
    }
}
