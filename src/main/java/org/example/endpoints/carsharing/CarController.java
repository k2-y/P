package org.example.endpoints.carsharing;

import org.example.dto.carsharing.CarRequest;
import org.example.dto.carsharing.CarResponse;
import org.example.dto.carsharing.PatchCarRequest;
import org.example.dto.carsharing.UpdateCarRequest;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarController implements CarApi {

    @Override
    public ResponseEntity<EntityModel<CarResponse>> createCar(CarRequest carRequest) {
        // Поскольку мы тренируем только архитектуру контрактов,
        // бизнес-логику и сохранение в БД мы пока не пишем.
        // Оставь тут просто return null;
        return null;
    }

    @Override
    public PagedModel<EntityModel<CarResponse>> getAllCars(int page, int size) {
        return null;
    }

    @Override
    public EntityModel<CarResponse> getCarById(Long id) {
        return null;
    }

    @Override
    public EntityModel<CarResponse> updateCar(Long id, UpdateCarRequest updateCarRequest) {
        return null;
    }

    @Override
    public EntityModel<CarResponse> patchCar(Long id, PatchCarRequest patchCarRequest) {
        return null;
    }


    @Override
    public void deleteCar(Long id) {

    }
}