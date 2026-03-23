package org.example.endpoints.carsharing;

import org.example.dto.carsharing.CreateRentRequest;
import org.example.dto.carsharing.PatchRentRequest;
import org.example.dto.carsharing.RentResponse;
import org.example.dto.carsharing.UpdateRentRequest;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RentController implements RentApi{
    @Override
    public ResponseEntity<EntityModel<RentResponse>> createRent(CreateRentRequest createRentRequest) {
        return null;
    }

    @Override
    public EntityModel<RentResponse> getRentById(Long id) {
        return null;
    }

    @Override
    public PagedModel<EntityModel<RentResponse>> getAllRents(int page, int size, Long carId, Long userId) {
        return null;
    }

    @Override
    public EntityModel<RentResponse> updateRent(Long id, UpdateRentRequest updateRentRequest) {
        return null;
    }

    @Override
    public EntityModel<RentResponse> patchRent(Long id, PatchRentRequest patchRentRequest) {
        return null;
    }

    @Override
    public void deleteRent(Long id) {

    }
}
