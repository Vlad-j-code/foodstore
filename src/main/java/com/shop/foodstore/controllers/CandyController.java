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
public class CandyController {

    private ProductService productService;

    public CandyController(ProductService productService) {
        this.productService = productService;
    }

    MainController mainController = new MainController(null);

    @GetMapping("/candy")
    public String candyPage(Model model) {
        return candy(1, "name", "asc", model);
    }

    @GetMapping("/candy/{pageNo}")
    public String candy(@PathVariable(value = "pageNo") int pageNo,
                        @RequestParam("sortField") String sortField,
                        @RequestParam("sortDir") String sortDir,
                        Model model) {
        Page<Product> page = productService.findPaginatedBy2Types("Chocolate", "Mints", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "candy";
    }

    @GetMapping("/candy/chocolate")
    public String chocolatePage(Model model) {
        return chocolate(1, "name", "asc", model);
    }

    @GetMapping("/candy/chocolate{pageNo}")
    public String chocolate(@PathVariable(value = "pageNo") int pageNo,
                        @RequestParam("sortField") String sortField,
                        @RequestParam("sortDir") String sortDir,
                        Model model) {
        Page<Product> page = productService.findPaginatedByType("Chocolate", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "chocolate";
    }

    @GetMapping("/candy/mints")
    public String mintsPage(Model model) {
        return mints(1, "name", "asc", model);
    }

    @GetMapping("/candy/mints{pageNo}")
    public String mints(@PathVariable(value = "pageNo") int pageNo,
                            @RequestParam("sortField") String sortField,
                            @RequestParam("sortDir") String sortDir,
                            Model model) {
        Page<Product> page = productService.findPaginatedByType("Mints", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "mints";
    }
}
