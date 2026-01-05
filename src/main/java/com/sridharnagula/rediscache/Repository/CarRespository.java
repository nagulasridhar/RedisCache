package com.sridharnagula.rediscache.Repository;

import com.sridharnagula.rediscache.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRespository extends JpaRepository<Car,Integer> {
}
