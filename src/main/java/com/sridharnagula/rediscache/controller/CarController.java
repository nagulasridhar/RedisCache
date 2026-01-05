package com.sridharnagula.rediscache.controller;

import com.sridharnagula.rediscache.models.Car;
import com.sridharnagula.rediscache.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CarController {
    private CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }


    @GetMapping("/car/{id}")
    public ResponseEntity getCar(@PathVariable("id") int id){
        return ResponseEntity.ok(
                carService.getCar(id)
                );
    }
    @GetMapping("/car")
    public ResponseEntity getAllCars(){
        return ResponseEntity.ok(
                carService.getAllCars()
        );
    }

    @PostMapping("/car")
    public ResponseEntity saveCar(@RequestBody Car car){
        return ResponseEntity.ok(
                carService.saveCar(car)
        );
    }
}
