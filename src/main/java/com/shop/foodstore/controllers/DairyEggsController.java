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
public class DairyEggsController {

    private ProductService productService;

    public DairyEggsController(ProductService productService) {
        this.productService = productService;
    }

    MainController mainController = new MainController(null);

    @GetMapping("/dairy-eggs")
    public String dairyEggsPage(Model model) {
        return dairyEggs(1, "name", "asc", model);
    }

    @GetMapping("/dairy-eggs/{pageNo}")
    public String dairyEggs(@PathVariable(value = "pageNo") int pageNo,
                            @RequestParam("sortField") String sortField,
                            @RequestParam("sortDir") String sortDir,
                            Model model) {
        Page<Product> page = productService.findPaginatedBy3Types("Eggs", "Cheese", "Milk", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "dairyEggs";
    }

    @GetMapping("/dairy-eggs/eggs")
    public String eggsPage(Model model) {
        return eggs(1, "name", "asc", model);
    }

    @GetMapping("/dairy-eggs/eggs{pageNo}")
    public String eggs(@PathVariable(value = "pageNo") int pageNo,
                            @RequestParam("sortField") String sortField,
                            @RequestParam("sortDir") String sortDir,
                            Model model) {
        Page<Product> page = productService.findPaginatedByType("Eggs", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "eggs";
    }

    @GetMapping("/dairy-eggs/cheese")
    public String cheesePage(Model model) {
        return cheese(1, "name", "asc", model);
    }

    @GetMapping("/dairy-eggs/cheese{pageNo}")
    public String cheese(@PathVariable(value = "pageNo") int pageNo,
                       @RequestParam("sortField") String sortField,
                       @RequestParam("sortDir") String sortDir,
                       Model model) {
        Page<Product> page = productService.findPaginatedByType("Cheese", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "cheese";
    }

    @GetMapping("/dairy-eggs/milk")
    public String milkPage(Model model) {
        return milk(1, "name", "asc", model);
    }

    @GetMapping("/dairy-eggs/milk{pageNo}")
    public String milk(@PathVariable(value = "pageNo") int pageNo,
                       @RequestParam("sortField") String sortField,
                       @RequestParam("sortDir") String sortDir,
                       Model model) {
        Page<Product> page = productService.findPaginatedByType("Milk", pageNo, PAGE_SIZE, sortField, sortDir);
        mainController.models(pageNo, sortField, sortDir, model, page);
        return "milk";
    }
}
