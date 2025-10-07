package com.trex.display_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ADDITION-SERVICE")
public interface additionInterface {

    @GetMapping("/add/{num1}/{num2}")
    public ResponseEntity<?> add(@PathVariable int num1, @PathVariable int num2);
}
