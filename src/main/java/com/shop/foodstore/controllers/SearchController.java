package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SearchController {

    private final ProductService productService;

    public SearchController(ProductService productService) {
        this.productService = productService;
    }

    @RequestMapping(path = {"/search"})
    public String search(Model model, @RequestParam String keyword) {
        List<Product> products = productService.searchList(keyword);
        model.addAttribute("products", products);
        model.addAttribute("product", new Product());
        return "search";
    }
}
