package com.sridharnagula.rediscache.service;

import com.sridharnagula.rediscache.Repository.CarRespository;
import com.sridharnagula.rediscache.models.Car;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarServicceImpl implements CarService{

    private  CarRespository carRespository;

    public CarServicceImpl(CarRespository carRespository) {
        this.carRespository = carRespository;
    }

    @Override
    public Car getCar(int id) {
        Optional<Car> optionalCar = carRespository.findById(id);
        return optionalCar.get();
    }

    @Override
    public List<Car> getAllCars() {
        return carRespository.findAll();
    }

    @Override
    public Car saveCar(Car car) {
        Car savedCar = (Car) carRespository.save(car);
        return savedCar;
    }
}
