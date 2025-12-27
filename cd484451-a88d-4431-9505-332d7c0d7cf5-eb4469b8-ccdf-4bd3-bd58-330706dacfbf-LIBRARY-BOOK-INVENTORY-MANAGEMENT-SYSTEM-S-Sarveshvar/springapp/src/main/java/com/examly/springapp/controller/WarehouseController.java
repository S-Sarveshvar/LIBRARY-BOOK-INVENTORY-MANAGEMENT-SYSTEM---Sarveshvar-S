package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.service.WarehouseService;
import com.examly.springapp.model.Warehouse;
// @RestController
// @RequestMapping("/api/warehouses")
// public class WarehouseController {
//     @GetMapping("/{id}")
//     public String getWarehouses(@PathVariable Long id) {
//         return "warehouses";
//     }
// }

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse) {
        return new ResponseEntity<>(warehouseService.addWarehouse(warehouse), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.getWarehouseById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWarehouse(@PathVariable Long id) {
        return ResponseEntity.ok(warehouseService.deleteWarehouse(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(
            @PathVariable Long id,
            @RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(warehouseService.updateWarehouse(id, warehouse));
    }
    @GetMapping("/location/{location}")
public ResponseEntity<?> getWarehousesByLocation(
        @PathVariable String location) {

    List<Warehouse> warehouses =
            warehouseService.getWarehousesByLocation(location);

    if (warehouses.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No warehouses found at location: " + location);
    }

    return ResponseEntity.ok(warehouses);
}
    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {

        Optional<Warehouse> warehouse =
                warehouseService.getWarehouseByLocationAndName(location, name);

        if (warehouse.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.ok(List.of(warehouse.get()));
    }

    @GetMapping("/location-only/{location}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocationOnly(
            @PathVariable String location) {

        List<Warehouse> warehouses =
                warehouseService.getWarehousesByLocation(location);

        if (warehouses.isEmpty()) {
            return ResponseEntity.noContent().build(); // 👈 204
        }   
        return ResponseEntity.ok(warehouses);
    }
}
