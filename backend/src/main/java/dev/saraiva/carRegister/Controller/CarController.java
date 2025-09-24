package dev.saraiva.carRegister.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.saraiva.carRegister.Repository.CarRepository;
import dev.saraiva.carRegister.car.Car;
import dev.saraiva.carRegister.car.CarRequestDTO;
import dev.saraiva.carRegister.car.CarResponseDTO;

@RestController
@RequestMapping("car")
public class CarController {

    @Autowired
    private CarRepository repository;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping()
    public void saveCar(@RequestBody CarRequestDTO data){

        Car carData = new Car(data);
        repository.save(carData);
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping()
    public List<CarResponseDTO> getAll() {

        List<CarResponseDTO> carList = repository.findAll().stream().map(CarResponseDTO::new).toList();
        return carList;
    }
}
