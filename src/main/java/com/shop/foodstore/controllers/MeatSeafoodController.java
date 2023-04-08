package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Product;
import com.shop.foodstore.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import static com.shop.foodstore.controllers.MainController.PAGE_SIZE;

@Controller
public class MeatSeafoodController {

    private ProductService productService;

    public MeatSeafoodController(ProductService productService) {
        this.productService = productService;
    }

    MainController mainController = new MainController(null);

    @GetMapping("/meat-seafood")
    public String meatSeafoodPage(Model model) {
        return meatSeafood(1, "name", "asc", model);
    }

    @GetMapping("/meat-seafood/{pageNo}")
    public String meatSeafood(@PathVariable(value = "pageNo") int pageNo,
                              @RequestParam("sortField") String sortField,
                              @RequestParam("sortDir") String sortDir,
                              Model model) {
        Page<Product> page = productService.findPaginatedBy4Types("Chicken", "Pork", "Beef", "Fish", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "meatSeafood";
    }

    @GetMapping("/meat-seafood/chicken")
    public String chickenPage(Model model) {
        return chicken(1, "name", "asc", model);
    }

    @GetMapping("/meat-seafood/chicken{pageNo}")
    public String chicken(@PathVariable(value = "pageNo") int pageNo,
                         @RequestParam("sortField") String sortField,
                         @RequestParam("sortDir") String sortDir,
                         Model model) {
        Page<Product> page = productService.findPaginatedByType("Chicken", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "chicken";
    }

    @GetMapping("/meat-seafood/pork")
    public String porkPage(Model model) {
        return pork(1, "name", "asc", model);
    }

    @GetMapping("/meat-seafood/pork{pageNo}")
    public String pork(@PathVariable(value = "pageNo") int pageNo,
                          @RequestParam("sortField") String sortField,
                          @RequestParam("sortDir") String sortDir,
                          Model model) {
        Page<Product> page = productService.findPaginatedByType("Pork", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "pork";
    }

    @GetMapping("/meat-seafood/beef")
    public String beefPage(Model model) {
        return beef(1, "name", "asc", model);
    }

    @GetMapping("/meat-seafood/beef{pageNo}")
    public String beef(@PathVariable(value = "pageNo") int pageNo,
                       @RequestParam("sortField") String sortField,
                       @RequestParam("sortDir") String sortDir,
                       Model model) {
        Page<Product> page = productService.findPaginatedByType("Beef", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "beef";
    }

    @GetMapping("/meat-seafood/fish")
    public String fishPage(Model model) {
        return fish(1, "name", "asc", model);
    }

    @GetMapping("/meat-seafood/fish{pageNo}")
    public String fish(@PathVariable(value = "pageNo") int pageNo,
                       @RequestParam("sortField") String sortField,
                       @RequestParam("sortDir") String sortDir,
                       Model model) {
        Page<Product> page = productService.findPaginatedByType("Fish", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "fish";
    }
}
