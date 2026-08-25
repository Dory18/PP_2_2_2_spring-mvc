package web.service;

import web.model.Car;

public interface CarService {
    Car[] getCarByCount(Integer count);
}
