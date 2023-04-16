package com.shop.foodstore.repository;

import com.shop.foodstore.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = "SELECT * FROM products WHERE type = ?", nativeQuery = true)
    Page<Product> findProductByType(String type, Pageable pageable);

    @Query(value = "SELECT * FROM products WHERE type = ? OR type = ?", nativeQuery = true)
    Page<Product> findProductBy2Types(String type1, String type2, Pageable pageable);

    @Query(value = "SELECT * FROM products WHERE type = ? OR type = ? OR type = ?", nativeQuery = true)
    Page<Product> findProductBy3Types(String type1, String type2, String type3, Pageable pageable);

    @Query(value = "SELECT * FROM products WHERE type = ? OR type = ? OR type = ? OR type = ?", nativeQuery = true)
    Page<Product> findProductBy4Types(String type1, String type2, String type3, String type4, Pageable pageable);

    @Query(value = "SELECT p FROM Product p WHERE p.name LIKE %?1%")
    Page<Product> findProductsByName(String name, Pageable pageable);

    @Query(value = "SELECT p FROM Product p WHERE p.name LIKE %?1%")
    List<Product> findListProductsByName(String name);

    Optional<Product> findById(Long id);
}
