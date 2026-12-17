package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SupplierRepository extends JpaRepository<Supplier, UUID> {
}