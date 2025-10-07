package com.trex.display_service.service;

import com.trex.display_service.feign.additionInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DisplayService {

    @Autowired
    additionInterface additionInterface;

    public ResponseEntity<?> display(int n1, int n2) {
        try{
            ResponseEntity<?> response = additionInterface.add(n1, n2);

            String answer = n1 + " + " + n2 + " = " + response.getBody();

            return new ResponseEntity<>( answer,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
