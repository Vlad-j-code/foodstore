package com.shop.foodstore.service.impl;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.repository.ProductRepository;
import com.shop.foodstore.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Page<Product> findAll(int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findAll(pageable);
    }

    @Override
    public Page<Product> findPaginatedBy2Types(String type1, String type2, int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findProductBy2Types(type1, type2, pageable);
    }

    @Override
    public Page<Product> findPaginatedBy3Types(String type1, String type2, String type3, int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findProductBy3Types(type1, type2, type3, pageable);
    }

    @Override
    public Page<Product> findPaginatedBy4Types(String type1, String type2, String type3, String type4, int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findProductBy4Types(type1, type2, type3, type4, pageable);
    }

    @Override
    public Page<Product> search(String keyword, int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findProductsByName(keyword, pageable);
    }

    @Override
    public List<Product> searchList(String keyword) {
        return productRepository.findListProductsByName(keyword);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Page<Product> findPaginatedByType(String type, int pageNo, int pageSize, String sortField, String sortDirection) {
        Pageable pageable = getPageable(pageNo, pageSize, sortField, sortDirection);
        return productRepository.findProductByType(type, pageable);
    }

    private Pageable getPageable(int pageNo, int pageSize, String sortField, String sortDirection) {
        Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() :
                Sort.by(sortField).descending();
        return PageRequest.of(pageNo - 1, pageSize, sort);
    }
}
