package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class OrderController {

 private final ProductRepository products;
 private final CustomerRepository customers;
 private final OrderRepository orders;

 public OrderController(ProductRepository p,
                        CustomerRepository c,
                        OrderRepository o) {
  products = p;
  customers = c;
  orders = o;
 }

 @PostMapping("/orders/create")
 public String create(@RequestParam("productId") Long productId,
                      @RequestParam("quantity") Integer quantity,
                      HttpSession session,
                      RedirectAttributes flash) {

  Long customerId = (Long) session.getAttribute("customerId");
  if (customerId == null) {
   return "redirect:/login";
  }

  Product p = products.findById(productId).orElse(null);

  if (quantity == null || quantity < 1 || quantity > 20) {
   flash.addFlashAttribute("error", "Количество должно быть от 1 до 20.");
   return "redirect:/products/" + productId;
  }

  if (p == null || p.getStock() < quantity) {
   flash.addFlashAttribute("error", "Недостаточно товара на складе.");
   return "redirect:/catalog";
  }

  Order o = new Order();
  o.setCustomer(customers.findById(customerId).orElseThrow());
  o.setProduct(p);
  o.setQuantity(quantity);
  o.setOrderDate(LocalDate.now());
  o.setStatus("Новый");
  o.setTotalPrice(p.getPrice().multiply(BigDecimal.valueOf(quantity)));

  p.setStock(p.getStock() - quantity);
  products.save(p);
  orders.save(o);

  flash.addFlashAttribute("success", "Заказ успешно оформлен!");
  return "redirect:/my-orders";
 }

 @GetMapping("/my-orders")
 public String myOrders(HttpSession s, Model m) {
  Long id = (Long) s.getAttribute("customerId");
  if (id == null) {
   return "redirect:/login";
  }

  m.addAttribute("orders", orders.findByCustomerIdOrderByOrderDateDesc(id));
  return "my-orders";
 }
}