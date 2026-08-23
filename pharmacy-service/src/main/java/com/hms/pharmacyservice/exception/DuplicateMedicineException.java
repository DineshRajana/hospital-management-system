package com.hms.pharmacyservice.exception;

public class DuplicateMedicineException extends RuntimeException {

    public DuplicateMedicineException(String message) {
        super(message);
    }
}