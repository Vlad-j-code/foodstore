package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    private ProductService productService;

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
        models(pageNo, sortField, sortDir, model, page);
        return "allProducts";
    }

    void models(@PathVariable("pageNo") int pageNo, @RequestParam("sortField") String sortField, @RequestParam("sortDir") String sortDir, Model model, Page<Product> page) {
        model.addAttribute("products", page.getContent());
        model.addAttribute("product", new Product());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");
    }
}
