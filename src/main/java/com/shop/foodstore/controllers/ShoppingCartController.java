package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.User;
import com.shop.foodstore.service.ProductService;
import com.shop.foodstore.service.ShoppingCartService;
import com.shop.foodstore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    private final ProductService productService;

    private final UserService userService;

    private static final String REDIRECT_CART = "redirect:/shoppingCart";

    @Autowired
    public ShoppingCartController(ShoppingCartService shoppingCartService, ProductService productService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.productService = productService;
        this.userService = userService;
    }

    @GetMapping("/shoppingCart")
    public String shoppingCart(Model model) {
        model.addAttribute("size", shoppingCartService.getProductsInCart().size());
        model.addAttribute("products", shoppingCartService.getProductsInCart().entrySet());
        model.addAttribute("total", shoppingCartService.getTotal().toString());
        model.addAttribute("totalCalories", shoppingCartService.getTotalCalories());
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            User user = userService.findUserByEmail(email);
            model.addAttribute("days", shoppingCartService.calculateHowManyDaysFoodWillLast(user));
        }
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
        return REDIRECT_CART;
    }

    @GetMapping("/shoppingCart/removeLine/{productId}")
    public String removeLineFromCart(@PathVariable("productId") Long productId) {
        productService.findById(productId).ifPresent(shoppingCartService::removeProductLine);
        return REDIRECT_CART;
    }

    @GetMapping("/shoppingCart/removeAll")
    public String removeProductFromCart() {
        shoppingCartService.removeAll();
        return REDIRECT_CART;
    }

}
