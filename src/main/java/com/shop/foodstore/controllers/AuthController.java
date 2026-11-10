package com.shop.foodstore.controllers;

import com.shop.foodstore.entity.User;
import com.shop.foodstore.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/register")
    public String registerGet(Model model){
        User user = new User();
        model.addAttribute("user", user);
        return "register";
    }

    @PostMapping("/register/save")
    public String registerPOST(@Valid @ModelAttribute("user") User user, BindingResult bindingResult, Model model) {
        User userExists = userService.findUserByEmail(user.getEmail());
        if (userExists != null && userExists.getEmail() != null && !userExists.getEmail().isEmpty()) {
            bindingResult.rejectValue("email", null,
                    "There is already an account registered with the same email");
        }
        if (bindingResult.hasErrors()) {
            return "register";
        }
        userService.addUser(user);
        return "redirect:/register?success";
    }
}
