package com.example.demo.config;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;

@Configuration
public class DemoData {
 @Bean CommandLineRunner seed(CategoryRepository cats, ManufacturerRepository makers, ProductRepository products,
                              CustomerRepository customers, PasswordEncoder encoder) {
  return args -> {
   if(cats.count()==0){
    Category a=new Category(); a.setName("Аниме"); a.setDescription("Фигурки персонажей аниме"); cats.save(a);
    Category g=new Category(); g.setName("Видеоигры"); g.setDescription("Фигурки героев игр"); cats.save(g);
    Category m=new Category(); m.setName("Кино и комиксы"); m.setDescription("Герои фильмов и комиксов"); cats.save(m);
   }
   if(makers.count()==0){
    Manufacturer x=new Manufacturer(); x.setName("Good Smile Company"); x.setCountry("Япония"); makers.save(x);
    Manufacturer y=new Manufacturer(); y.setName("Bandai"); y.setCountry("Япония"); makers.save(y);
   }
   if(products.count()==0){
    Product p=new Product(); p.setTitle("Коллекционная фигурка героя"); p.setCategory(cats.findAll().get(0));
    p.setManufacturer(makers.findAll().get(0)); p.setPrice(new BigDecimal("4990.00")); p.setStock(10);
    p.setHeight(18.0); p.setDescription("Демонстрационная коллекционная фигурка."); products.save(p);
    Product p2=new Product(); p2.setTitle("Фигурка игрового персонажа"); p2.setCategory(cats.findAll().get(1));
    p2.setManufacturer(makers.findAll().get(1)); p2.setPrice(new BigDecimal("6290.00")); p2.setStock(6);
    p2.setHeight(21.0); p2.setDescription("Демонстрационный товар из категории видеоигр."); products.save(p2);
   }
   if(customers.findByEmail("admin@figurestore.local").isEmpty()){
    Customer c=new Customer(); c.setFullname("Администратор"); c.setEmail("admin@figurestore.local");
    c.setAddress("Адрес магазина"); c.setPasswordHash(encoder.encode("Admin12345")); c.setRole("ADMIN"); customers.save(c);
   }
  };
 }
}
