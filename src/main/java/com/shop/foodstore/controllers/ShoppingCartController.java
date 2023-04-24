package com.shop.foodstore.controllers;

import com.shop.foodstore.service.ProductService;
import com.shop.foodstore.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    private final ProductService productService;

    @Autowired
    public ShoppingCartController(ShoppingCartService shoppingCartService, ProductService productService) {
        this.shoppingCartService = shoppingCartService;
        this.productService = productService;
    }

    @GetMapping("/shoppingCart")
    public String shoppingCart(Model model) {
        model.addAttribute("size", shoppingCartService.getProductsInCart().size());
        model.addAttribute("products", shoppingCartService.getProductsInCart().entrySet());
        model.addAttribute("total", shoppingCartService.getTotal().toString());
        return "cart";
    }

    @GetMapping("/shoppingCart/addProduct/{productId}")
    public String addProductToCart(@PathVariable("productId") Long productId, @RequestHeader(value = HttpHeaders.REFERER, required = false) final String referrer) {
        productService.findById(productId).ifPresent(shoppingCartService::addProduct);
        return "redirect:" + referrer;
    }

    @GetMapping("/shoppingCart/removeProduct/{productId}")
    public String removeProductFromCart(@PathVariable("productId") Long productId) {
        productService.findById(productId).ifPresent(shoppingCartService::removeProduct);
        return "redirect:/shoppingCart";
    }

    @GetMapping("/shoppingCart/removeLine/{productId}")
    public String removeLineFromCart(@PathVariable("productId") Long productId) {
        productService.findById(productId).ifPresent(shoppingCartService::removeProductLine);
        return "redirect:/shoppingCart";
    }

    @GetMapping("/shoppingCart/removeAll")
    public String removeProductFromCart() {
        shoppingCartService.removeAll();
        return "redirect:/shoppingCart";
    }

}
