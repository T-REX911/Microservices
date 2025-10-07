package com.trex.addition_service.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AdditionService {

    public ResponseEntity<?> add(int num1, int num2) {
        try {
            return new ResponseEntity<>(num1/num2,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_ACCEPTABLE);
        }
    }
}
