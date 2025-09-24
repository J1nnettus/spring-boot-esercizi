package com.example.math3.controller;

import com.example.math3.dto.MathRequest;  // Import DTO per JSON (solo per multiply)
import com.example.math3.service.MathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/math")
@CrossOrigin(origins = "*")
public class MathController {

    @Autowired
    private MathService mathService;

    @GetMapping("/add/{a}/{b}")
    public ResponseEntity<Double> add(@PathVariable double a, @PathVariable double b) {

        double result = mathService.add(a, b);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/subtract")
    public ResponseEntity<Double> subtract(@RequestParam double a, @RequestParam double b) {

        double result = mathService.subtract(a, b);
        return ResponseEntity.ok(result);
    }


    @PostMapping("/multiply")
    public ResponseEntity<Double> multiply(@RequestBody MathRequest request) {  // @RequestBody deserializza JSON in DTO

        double result = mathService.multiply(request.getA(), request.getB());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/divide")
    public ResponseEntity<Double> divide(@RequestParam double a, @RequestParam double b) {
        double result = mathService.divide(a, b);
        return ResponseEntity.ok(result);
    }
}