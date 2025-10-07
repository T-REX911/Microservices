package com.trex.addition_service.controller;

import com.trex.addition_service.service.AdditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/add")
public class AdditionController {
    @Autowired
    AdditionService additionService;
    @GetMapping("/{num1}/{num2}")
    public ResponseEntity<?> add(@PathVariable int num1,@PathVariable int num2){
        return additionService.add(num1,num2);
    }
}
