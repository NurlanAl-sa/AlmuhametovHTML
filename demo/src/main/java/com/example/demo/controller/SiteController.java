package com.example.demo.controller;

import com.example.demo.entity.Customer;
import com.example.demo.repository.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class SiteController {

 private final ProductRepository products;
 private final CategoryRepository categories;
 private final CustomerRepository customers;
 private final PasswordEncoder encoder;

 public SiteController(ProductRepository p,
                       CategoryRepository c,
                       CustomerRepository u,
                       PasswordEncoder e) {
  products = p;
  categories = c;
  customers = u;
  encoder = e;
 }

 @GetMapping("/")
 public String home(Model m) {
  m.addAttribute("products", products.findAll());
  return "index";
 }

 @GetMapping("/catalog")
 public String catalog(@RequestParam(value = "category", required = false) Long category,
                       Model m) {
  m.addAttribute("products", category == null
          ? products.findAll()
          : products.findByCategoryId(category));
  m.addAttribute("categories", categories.findAll());
  return "catalog";
 }

 @GetMapping("/products/{id}")
 public String product(@PathVariable("id") Long id, Model m) {
  return products.findById(id)
          .map(p -> {
           m.addAttribute("product", p);
           return "product";
          })
          .orElse("redirect:/catalog");
 }

 @GetMapping("/register")
 public String registerForm(Model m) {
  m.addAttribute("customer", new Customer());
  return "register";
 }

 @PostMapping("/register")
 public String register(@Valid @ModelAttribute Customer c,
                        BindingResult result,
                        @RequestParam("password") String password,
                        Model m) {
  if (password.length() < 8) {
   m.addAttribute("error", "Пароль должен содержать минимум 8 символов.");
   return "register";
  }
  if (customers.findByEmail(c.getEmail()).isPresent()) {
   m.addAttribute("error", "Этот email уже зарегистрирован.");
   return "register";
  }
  if (result.hasErrors()) {
   return "register";
  }

  c.setPasswordHash(encoder.encode(password));
  c.setRole("USER");
  customers.save(c);
  return "redirect:/login?registered";
 }

 @GetMapping("/login")
 public String loginForm() {
  return "login";
 }

 @PostMapping("/login")
 public String login(@RequestParam("email") String email,
                     @RequestParam("password") String password,
                     HttpSession s,
                     Model m) {
  Optional<Customer> found = customers.findByEmail(email);
  if (found.isEmpty() || !encoder.matches(password, found.get().getPasswordHash())) {
   m.addAttribute("error", "Неверная почта или пароль.");
   return "login";
  }

  Customer c = found.get();
  s.setAttribute("customerId", c.getId());
  s.setAttribute("fullname", c.getFullname());
  s.setAttribute("role", c.getRole());
  return "redirect:/";
 }

 @PostMapping("/logout")
 public String logout(HttpSession s) {
  s.invalidate();
  return "redirect:/";
 }
}