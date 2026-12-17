package org.pm.consultationservice.exception;

public class ConsultationNotFoundException extends RuntimeException{
    public  ConsultationNotFoundException(String msg, Long id){
        super(msg);
    }
}
