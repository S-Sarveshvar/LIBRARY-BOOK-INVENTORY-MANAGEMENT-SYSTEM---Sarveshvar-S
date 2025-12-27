package com.examly.springapp.service;
import com.examly.springapp.repository.WarehouseRepo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepo warehouseRepo;
    public WarehouseServiceImpl(WarehouseRepo warehouseRepo) {
        this.warehouseRepo = warehouseRepo;
    }

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepo.findById(id).orElseThrow();
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existing = warehouseRepo.findById(id).orElseThrow();
        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());
        return warehouseRepo.save(existing);
    }
    @Override
    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepo.findByLocation(location);
    }
    @Override
    public Optional<Warehouse> getWarehouseByLocationAndName(String location, String name) {
        return warehouseRepo.findByLocationAndName(location, name);
    }
    @Override
    public String deleteWarehouse(Long id) {
        if (warehouseRepo.existsById(id)) {
            warehouseRepo.deleteById(id);
            return "Deleted Warehouse successfully";
        } else {
            return "Warehouse with ID " + id + " not found";
        }
    }

}
