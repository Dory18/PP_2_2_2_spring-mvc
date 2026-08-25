package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.Arrays;

@Service
public class CarServiceImpl implements CarService {
    private final Car[] carsList = new Car[]{
            new Car("BMV", 111, true),
            new Car("Audi", 222, false),
            new Car("Toyota", 333, false),
            new Car("Ford", 444, true),
            new Car("Honda", 555, true),};

    @Override
    public Car[] getCarByCount(Integer count) {
        if (count == null || count >= carsList.length || count <= 0) {
            return carsList;
        } else {
            return Arrays.copyOfRange(carsList, 0, count);
        }

    }

}
