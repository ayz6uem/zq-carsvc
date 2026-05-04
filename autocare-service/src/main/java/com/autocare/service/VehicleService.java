package com.autocare.service;

import com.autocare.entity.Vehicle;
import com.autocare.entity.dto.VehicleDTO;
import com.autocare.entity.vo.VehicleVO;

import java.util.List;

public interface VehicleService {

    Vehicle addVehicle(VehicleDTO dto, Long ownerId);

    Vehicle updateVehicle(Long id, VehicleDTO dto, Long ownerId);

    void deleteVehicle(Long id, Long ownerId);

    Vehicle getById(Long id);

    List<Vehicle> getVehiclesByOwnerId(Long ownerId);

    List<VehicleVO> getMyVehicles(Long ownerId);

    Vehicle getByPlateNo(String plateNo);
}
