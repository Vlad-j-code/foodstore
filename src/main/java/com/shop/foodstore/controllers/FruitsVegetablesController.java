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
public class FruitsVegetablesController {

    private ProductService productService;

    public FruitsVegetablesController(ProductService productService) {
        this.productService = productService;
    }

    MainController mainController = new MainController(null);

    @GetMapping("/fruits-vegetables")
    public String fruitsVegetablesPage(Model model) {
        return fruitsVegetables(1, "name", "asc", model);
    }

    @GetMapping("/fruits-vegetables/{pageNo}")
    public String fruitsVegetables(@PathVariable(value = "pageNo") int pageNo,
                                   @RequestParam("sortField") String sortField,
                                   @RequestParam("sortDir") String sortDir,
                                   Model model) {
        Page<Product> page = productService.findPaginatedBy2Types("Vegetables", "Fruits", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "fruitsVegetables";
    }

    @GetMapping("/fruits-vegetables/fruits")
    public String fruitsPage(Model model) {
        return fruits(1, "name", "asc", model);
    }

    @GetMapping("/fruits-vegetables/fruits{pageNo}")
    public String fruits(@PathVariable(value = "pageNo") int pageNo,
                         @RequestParam("sortField") String sortField,
                         @RequestParam("sortDir") String sortDir,
                         Model model) {
        Page<Product> page = productService.findPaginatedByType("Fruits", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "fruits";
    }

    @GetMapping("/fruits-vegetables/vegetables")
    public String vegetablesPage(Model model) {
        return vegetables(1, "name", "asc", model);
    }

    @GetMapping("/fruits-vegetables/vegetables{pageNo}")
    public String vegetables(@PathVariable(value = "pageNo") int pageNo,
                             @RequestParam("sortField") String sortField,
                             @RequestParam("sortDir") String sortDir,
                             Model model) {
        Page<Product> page = productService.findPaginatedByType("Vegetables", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "vegetables";
    }
}
