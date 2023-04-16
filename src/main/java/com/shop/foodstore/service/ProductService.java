package com.shop.foodstore.service;

import com.shop.foodstore.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    Page<Product> findAll(int pageNo, int pageSize, String sortField, String sortDirection);

    Page<Product> findPaginatedByType(String type, int pageNo, int pageSize, String sortField, String sortDirection);

    Page<Product> findPaginatedBy2Types(String type1, String type2, int pageNo, int pageSize, String sortField, String sortDirection);

    Page<Product> findPaginatedBy3Types(String type1, String type2, String type3, int pageNo, int pageSize, String sortField, String sortDirection);

    Page<Product> findPaginatedBy4Types(String type1, String type2, String type3, String type4, int pageNo, int pageSize, String sortField, String sortDirection);

    Page<Product> search(String keyword, int pageNo, int pageSize, String sortField, String sortDirection);

    List<Product> searchList(String keyword);

    Optional<Product> findById(Long id);
}
