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
public class BreakfastCerealController {

    private ProductService productService;

    public BreakfastCerealController(ProductService productService) {
        this.productService = productService;
    }

    MainController mainController = new MainController(null);

    @GetMapping("/breakfast-cereal")
    public String breakfastCerealPage(Model model) {
        return breakfastCereal(1, "name", "asc", model);
    }

    @GetMapping("/breakfast-cereal/{pageNo}")
    public String breakfastCereal(@PathVariable(value = "pageNo") int pageNo,
                                  @RequestParam("sortField") String sortField,
                                  @RequestParam("sortDir") String sortDir,
                                  Model model) {
        Page<Product> page = productService.findPaginatedBy2Types("Cereal", "Pancakes", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "breakfastCereal";
    }

    @GetMapping("/breakfast-cereal/cereal")
    public String cerealPage(Model model) {
        return cereal(1, "name", "asc", model);
    }

    @GetMapping("/breakfast-cereal/cereal{pageNo}")
    public String cereal(@PathVariable(value = "pageNo") int pageNo,
                                  @RequestParam("sortField") String sortField,
                                  @RequestParam("sortDir") String sortDir,
                                  Model model) {
        Page<Product> page = productService.findPaginatedByType("Cereal", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "cereal";
    }

    @GetMapping("/breakfast-cereal/pancakes")
    public String pancakesPage(Model model) {
        return pancakes(1, "name", "asc", model);
    }

    @GetMapping("/breakfast-cereal/pancakes{pageNo}")
    public String pancakes(@PathVariable(value = "pageNo") int pageNo,
                         @RequestParam("sortField") String sortField,
                         @RequestParam("sortDir") String sortDir,
                         Model model) {
        Page<Product> page = productService.findPaginatedByType("Pancakes", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "pancakes";
    }
}
