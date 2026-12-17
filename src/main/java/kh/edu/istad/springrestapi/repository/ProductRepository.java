package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
            SELECT p
            FROM Product AS p
            WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity
            """)
    List<Product> findAvailableProducts(
            @Param("isAvailable") Boolean isAvailable,
            @Param("quantity") Integer quantity
    );
}