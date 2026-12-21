package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

 private final ProductRepository products;
 private final CategoryRepository categories;
 private final ManufacturerRepository makers;
 private final OrderRepository orders;

 private static final Path UPLOAD_DIR = Path.of("uploads").toAbsolutePath().normalize();

 public AdminController(ProductRepository p,
                        CategoryRepository c,
                        ManufacturerRepository m,
                        OrderRepository o) {
  products = p;
  categories = c;
  makers = m;
  orders = o;
 }

 @GetMapping
 public String dashboard(Model m) {
  m.addAttribute("products", products.findAll());
  m.addAttribute("orders", orders.findAll());
  return "admin";
 }

 @GetMapping("/products/new")
 public String newProduct(Model m) {
  m.addAttribute("product", new Product());
  fill(m);
  return "product-form";
 }

 @GetMapping("/products/{id}/edit")
 public String edit(@PathVariable("id") Long id, Model m) {
  m.addAttribute("product", products.findById(id).orElseThrow());
  fill(m);
  return "product-form";
 }

 private void fill(Model m) {
  m.addAttribute("categories", categories.findAll());
  m.addAttribute("manufacturers", makers.findAll());
 }

 @PostMapping("/products/save")
 public String save(
         @RequestParam(value = "id", required = false) Long id,
         @RequestParam("title") String title,
         @RequestParam("categoryId") Long categoryId,
         @RequestParam("manufacturerId") Long manufacturerId,
         @RequestParam("price") java.math.BigDecimal price,
         @RequestParam("stock") Integer stock,
         @RequestParam("height") Double height,
         @RequestParam(value = "description", required = false) String description,
         @RequestParam(name = "image", required = false) MultipartFile image,
         Model m) throws IOException {

  Product p = id == null ? new Product() : products.findById(id).orElseThrow();

  if (title.isBlank() || price.signum() <= 0 || stock < 0 || height <= 0) {
   m.addAttribute("error", "Проверьте название, цену, остаток и высоту.");
   m.addAttribute("product", p);
   fill(m);
   return "product-form";
  }

  if (image != null && !image.isEmpty()) {
   String contentType = image.getContentType();
   if (contentType == null || !List.of("image/jpeg", "image/png", "image/webp", "image/gif").contains(contentType)) {
    m.addAttribute("error", "Можно загрузить изображение JPG, PNG, WEBP или GIF.");
    m.addAttribute("product", p);
    fill(m);
    return "product-form";
   }

   String original = image.getOriginalFilename() == null ? "image" : image.getOriginalFilename();
   String extension = original.lastIndexOf('.') >= 0
           ? original.substring(original.lastIndexOf('.')).toLowerCase()
           : "";

   if (!List.of(".jpg", ".jpeg", ".png", ".webp", ".gif").contains(extension)) {
    m.addAttribute("error", "Недопустимое расширение файла изображения.");
    m.addAttribute("product", p);
    fill(m);
    return "product-form";
   }

   Files.createDirectories(UPLOAD_DIR);
   String filename = UUID.randomUUID() + extension;
   image.transferTo(UPLOAD_DIR.resolve(filename));
   p.setImagePath("/uploads/" + filename);
  }

  p.setTitle(title);
  p.setCategory(categories.findById(categoryId).orElseThrow());
  p.setManufacturer(makers.findById(manufacturerId).orElseThrow());
  p.setPrice(price);
  p.setStock(stock);
  p.setHeight(height);
  p.setDescription(description);
  products.save(p);
  return "redirect:/admin";
 }

 @PostMapping("/orders/{id}/status")
 public String status(@PathVariable("id") Long id,
                      @RequestParam("status") String status) {
  if (List.of("Новый", "В обработке", "Отправлен", "Завершён", "Отменён").contains(status)) {
   Order o = orders.findById(id).orElseThrow();
   o.setStatus(status);
   orders.save(o);
  }
  return "redirect:/admin";
 }
}