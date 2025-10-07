package com.trex.display_service.controller;

import com.trex.display_service.service.DisplayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/display")
public class DisplayController {
    @Autowired
    DisplayService service;

    @GetMapping("/{n1}/{n2}")
    public ResponseEntity<?> display(@PathVariable int n1, @PathVariable int n2){
        return service.display(n1,n2);
    }
}
