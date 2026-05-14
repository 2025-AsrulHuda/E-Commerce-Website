package com.ecommerce;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String home(Model model) {
        return "index";
    }

    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(
        @RequestParam String username,
        @RequestParam String password,
        Model model) {

        boolean valid = userRepository
            .validateUser(username, password);

        if(valid) {
            return "redirect:/products";
        } else {
            model.addAttribute("error",
                "Wrong username or password!");
            return "login";
        }
    }

    @GetMapping("/products")
    public String products(Model model) {
        List<Product> products = 
            productRepository.getAllProducts();
        model.addAttribute("products", products);
        return "products";
    }

    @GetMapping("/cart")
    public String cart(Model model) {
        return "cart";
    }

    @GetMapping("/checkout")
    public String checkout(Model model) {
        return "checkout";
    }
    @GetMapping("/register")
    public String register(Model model) {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam String email,
        Model model) {

        try {
            userRepository.registerUser(
                username, password, email
            );
            model.addAttribute("success",
                "Registration successful! Please login!");
            return "login";
        } catch(Exception e) {
            model.addAttribute("error",
                "Registration failed! Try again!");
            return "register";
        }
    }
    @GetMapping("/admin")
    public String admin(Model model) {
        List<Product> products = 
            productRepository.getAllProducts();
        model.addAttribute("products", products);
        return "admin";
    }

    @PostMapping("/admin/addProduct")
    public String addProduct(
        @RequestParam String name,
        @RequestParam String description,
        @RequestParam double price,
        @RequestParam String image,
        Model model) {

        productRepository.addProduct(
            name, description, price, image
        );
        return "redirect:/admin";
    }

    @GetMapping("/admin/deleteProduct/{id}")
    public String deleteProduct(
        @PathVariable int id,
        Model model) {

        productRepository.deleteProduct(id);
        return "redirect:/admin";
    }
}