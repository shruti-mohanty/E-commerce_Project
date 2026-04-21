package com.cg.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.cg.entities.CartItem;
import com.cg.entities.Customer;
import com.cg.entities.Order;
import com.cg.entities.OrderProduct;
import com.cg.entities.Product;
import com.cg.repo.CartRepository;
import com.cg.repo.CustomerRepository;
import com.cg.repo.OrderRepository;
import com.cg.service.EcommerceService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/ecommerce")
public class EcommerceController {

    @Autowired
    private EcommerceService service;

    @Autowired
    private CustomerRepository customerRepo;
    

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // =========================
    // 🔥 SIGNUP (IMPORTANT)
    // =========================
    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> data) {

        String username = data.get("username");
        String password = data.get("password");
        String phone = data.getOrDefault("phone", "0000000000");

        // 🔹 1. Save in CUSTOMER table
        Customer cust = new Customer();
        cust.setCustName(username);
        cust.setPhoneNo(phone);
        customerRepo.save(cust);

        // 🔹 2. Save in USERS table (for login)
        String encodedPassword = passwordEncoder.encode(password);

        jdbcTemplate.update(
                "INSERT INTO users (username, password, enabled) VALUES (?, ?, ?)",
                username,
                encodedPassword,
                true
        );

        // 🔹 3. Save role in AUTHORITIES
        jdbcTemplate.update(
                "INSERT INTO authorities (username, authority) VALUES (?, ?)",
                username,
                "ROLE_USER"
        );

        return "User Registered Successfully";
    }

    // =========================
    // PRODUCTS
    // =========================
    @GetMapping("/viewproducts")
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // =========================
    // CART
    // =========================
    @PostMapping("/cart")
    public CartItem addItemToCart(
            @RequestParam Long custId,
            @RequestParam Long prodId,
            @RequestParam Integer qty) {

        return service.addToCart(custId, prodId, qty);
    }

    @GetMapping("/cart/{custId}")
    public List<CartItem> viewCart(@PathVariable Long custId) {
        return service.viewCart(custId);
    }

    @DeleteMapping("/cart/{id}")
    public void removeFromCart(@PathVariable Long id) {
        service.removeFromCart(id);
    }
    
    @PostMapping("/order/{custId}")
	public Order placeOrder(@PathVariable Long custId) {
	    return service.placeOrder(custId);
	}
	
	
	@GetMapping("/orders/{custId}")
	public List<Order> getOrders(@PathVariable Long custId) {
	    return service.getOrdersByCustomer(custId);
	}
    
    

}