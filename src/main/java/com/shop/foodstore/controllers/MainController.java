package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.service.ProductService;
import com.shop.foodstore.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
public class MainController {

    private final ProductService productService;

    @Autowired
    public MainController(ProductService productService) {
        this.productService = productService;
    }

    public static final int PAGE_SIZE = 6;

    @GetMapping("/home")
    public String homePage () {
        return "index";
    }

    @GetMapping("/all-products")
    public String allProductsPage(Model model) {
        return allProducts(1, "name", "asc", model);
    }

    @GetMapping("/all-products/{pageNo}")
    public String allProducts(@PathVariable(value = "pageNo") int pageNo,
                                   @RequestParam("sortField") String sortField,
                                   @RequestParam("sortDir") String sortDir,
                                   Model model) {
        Page<Product> page = productService.findAll(pageNo, PAGE_SIZE, sortField, sortDir);
        Models.models(pageNo, sortField, sortDir, model, page);
        return "allProducts";
    }


}
