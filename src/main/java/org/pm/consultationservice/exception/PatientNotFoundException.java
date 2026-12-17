package org.pm.consultationservice.exception;

public class PatientNotFoundException extends RuntimeException{

    public PatientNotFoundException(String msg, Long patientId){
        super(msg);
    }
}
