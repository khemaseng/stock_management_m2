package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
}