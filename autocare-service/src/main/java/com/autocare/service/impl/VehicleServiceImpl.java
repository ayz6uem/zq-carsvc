package com.autocare.service.impl;

import com.autocare.common.exception.BusinessException;
import com.autocare.dao.mapper.VehicleMapper;
import com.autocare.entity.Vehicle;
import com.autocare.entity.dto.VehicleDTO;
import com.autocare.entity.vo.VehicleVO;
import com.autocare.service.VehicleService;
import com.autocare.service.util.MaintenanceReminderCalculator;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleMapper vehicleMapper;
    private final MaintenanceReminderCalculator maintenanceReminderCalculator;

    @Override
    @Transactional
    @CacheEvict(value = "vehicles", key = "#ownerId")
    public Vehicle addVehicle(VehicleDTO dto, Long ownerId) {
        Vehicle existing = getByPlateNo(dto.getPlateNo());
        if (existing != null) {
            throw BusinessException.badRequest("该车牌号已存在");
        }

        Vehicle vehicle = new Vehicle();
        BeanUtils.copyProperties(dto, vehicle);
        vehicle.setOwnerId(ownerId);

        vehicleMapper.insert(vehicle);
        log.info("添加车辆成功: ownerId={}, plateNo={}", ownerId, vehicle.getPlateNo());
        return vehicle;
    }

    @Override
    @Transactional
    @CacheEvict(value = "vehicles", key = "#ownerId")
    public Vehicle updateVehicle(Long id, VehicleDTO dto, Long ownerId) {
        Vehicle vehicle = vehicleMapper.selectById(id);
        if (vehicle == null) {
            throw BusinessException.notFound("车辆不存在");
        }

        if (!vehicle.getOwnerId().equals(ownerId)) {
            throw BusinessException.forbidden("无权修改该车辆信息");
        }

        if (!vehicle.getPlateNo().equals(dto.getPlateNo())) {
            Vehicle existing = getByPlateNo(dto.getPlateNo());
            if (existing != null && !existing.getId().equals(id)) {
                throw BusinessException.badRequest("该车牌号已存在");
            }
        }

        BeanUtils.copyProperties(dto, vehicle, "id", "ownerId");
        vehicleMapper.updateById(vehicle);
        log.info("更新车辆成功: id={}", id);
        return vehicle;
    }

    @Override
    @Transactional
    @CacheEvict(value = "vehicles", key = "#ownerId")
    public void deleteVehicle(Long id, Long ownerId) {
        Vehicle vehicle = vehicleMapper.selectById(id);
        if (vehicle == null) {
            throw BusinessException.notFound("车辆不存在");
        }

        if (!vehicle.getOwnerId().equals(ownerId)) {
            throw BusinessException.forbidden("无权删除该车辆");
        }

        vehicleMapper.deleteById(id);
        log.info("删除车辆成功: id={}", id);
    }

    @Override
    @Cacheable(value = "vehicle", key = "#id")
    public Vehicle getById(Long id) {
        return vehicleMapper.selectById(id);
    }

    @Override
    public List<Vehicle> getVehiclesByOwnerId(Long ownerId) {
        return vehicleMapper.selectList(
                new LambdaQueryWrapper<Vehicle>()
                        .eq(Vehicle::getOwnerId, ownerId)
                        .orderByDesc(Vehicle::getCreatedAt)
        );
    }

    @Override
    @Cacheable(value = "vehicles", key = "#ownerId")
    public List<VehicleVO> getMyVehicles(Long ownerId) {
        List<Vehicle> vehicles = getVehiclesByOwnerId(ownerId);
        return vehicles.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public Vehicle getByPlateNo(String plateNo) {
        return vehicleMapper.selectOne(
                new LambdaQueryWrapper<Vehicle>()
                        .eq(Vehicle::getPlateNo, plateNo)
                        .last("LIMIT 1")
        );
    }

    private VehicleVO convertToVO(Vehicle vehicle) {
        VehicleVO vo = new VehicleVO();
        BeanUtils.copyProperties(vehicle, vo);
        vo.setNeedsMaintenance(maintenanceReminderCalculator.needsMaintenance(vehicle));
        return vo;
    }
}
