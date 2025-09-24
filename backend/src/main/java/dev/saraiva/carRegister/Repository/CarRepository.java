package dev.saraiva.carRegister.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.saraiva.carRegister.car.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

}
