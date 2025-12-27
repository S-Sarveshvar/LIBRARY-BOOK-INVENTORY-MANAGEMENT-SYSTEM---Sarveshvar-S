package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Warehouse;

public interface WarehouseService {
    Warehouse addWarehouse(Warehouse warehouse);
    List<Warehouse> getAllWarehouses();
    Warehouse getWarehouseById(Long id);
    Warehouse updateWarehouse(Long id, Warehouse warehouse);
    String deleteWarehouse(Long id);

    // 🔴 Optional-returning methods
    List<Warehouse> getWarehousesByLocation(String location);

    Optional<Warehouse> getWarehouseByLocationAndName(String location, String name);
}
