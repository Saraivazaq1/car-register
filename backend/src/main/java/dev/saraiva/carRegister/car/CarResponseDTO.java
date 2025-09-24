package dev.saraiva.carRegister.car;

public record CarResponseDTO(Long id, String title, String image, Integer price) {

    public CarResponseDTO(Car car) {
        this(car.getId(), car.getTitle(), car.getImage(), car.getPrice());
    }
}
