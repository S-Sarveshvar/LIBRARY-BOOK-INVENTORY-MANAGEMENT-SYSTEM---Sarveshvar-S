package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.*;
@Repository

public interface WarehouseRepo extends JpaRepository<Warehouse, Long> {

    Optional<Warehouse> findByLocationAndName(String location, String name);

    List<Warehouse> findByLocation(String location);
}
