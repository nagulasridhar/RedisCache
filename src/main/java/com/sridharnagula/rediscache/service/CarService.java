package com.sridharnagula.rediscache.service;

import com.sridharnagula.rediscache.models.Car;

import java.util.List;

public interface CarService {
    Car getCar(int id);
    List<Car> getAllCars();
    Car saveCar(Car car);
}
