package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.Order;
import com.shop.foodstore.entity.Product;
import com.shop.foodstore.entity.User;
import com.shop.foodstore.repository.OrderRepository;
import com.shop.foodstore.service.OrderService;
import com.shop.foodstore.service.ProductService;
import com.shop.foodstore.service.ShoppingCartService;
import com.shop.foodstore.service.UserService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    private final ProductService productService;

    private final UserService userService;

    private final OrderService orderService;

    private final OrderRepository orderRepository;

    private static final String REDIRECT_CART = "redirect:/cart";

    @Autowired
    public ShoppingCartController(ShoppingCartService shoppingCartService, ProductService productService,
            UserService userService, OrderService orderService, OrderRepository orderRepository) {
        this.shoppingCartService = shoppingCartService;
        this.productService = productService;
        this.userService = userService;
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/cart")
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

    @GetMapping("/cart/addProduct/{productId}")
    public String addProductToCart(@PathVariable("productId") Long productId, @RequestHeader(value = HttpHeaders.REFERER, required = false) final String referrer) {
        productService.findById(productId).ifPresent(shoppingCartService::addProduct);
        return "redirect:" + referrer;
    }

    @GetMapping("/cart/removeProduct/{productId}")
    public String removeProductFromCart(@PathVariable("productId") Long productId) {
        productService.findById(productId).ifPresent(shoppingCartService::removeProduct);
        return REDIRECT_CART;
    }

    @GetMapping("/cart/removeLine/{productId}")
    public String removeLineFromCart(@PathVariable("productId") Long productId) {
        productService.findById(productId).ifPresent(shoppingCartService::removeProductLine);
        return REDIRECT_CART;
    }

    @GetMapping("/cart/removeAll")
    public String removeProductFromCart() {
        shoppingCartService.removeAll();
        return REDIRECT_CART;
    }

    @PostMapping("/checkout")
    public String checkout(Authentication authentication) {

        // Get authenticated user's email
        String email = authentication.getName();

        // Find user in database
        User user = userService.findUserByEmail(email);
        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        // Get products from ShoppingCartService
        Map<Product, Integer> products = shoppingCartService.getProductsInCart();

        if (products == null || products.isEmpty()) {
            return REDIRECT_CART;
        }

        // Create order
        Order order = orderService.createOrder(user, products);

        // Clear shopping cart
        shoppingCartService.removeAll();

        return "redirect:/checkout/" + order.getOrderNumber();
    }

    @GetMapping("/checkout/{orderNumber}")
    public String checkoutConfirmation(@PathVariable String orderNumber, Authentication authentication, Model model) {

        User user = userService.findUserByEmail(authentication.getName());
        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        Order order = orderRepository
                .findByOrderNumberAndUser(orderNumber, user)
                .orElseThrow(() -> new IllegalStateException("Order not found"));

        long remainingDays = orderService.calculateRemainingDeliveryDays(order);

        model.addAttribute("order", order);
        model.addAttribute("remainingDays", remainingDays);

        return "checkout";
    }

}
