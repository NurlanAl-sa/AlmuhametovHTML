package com.example.demo.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="orders")
public class Order {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="customer_id", nullable=false) private Customer customer;
    @ManyToOne(optional=false) @JoinColumn(name="product_id", nullable=false) private Product product;
    private Integer quantity;
    @Column(name="order_date") private LocalDate orderDate;
    private String status;
    @Column(name="total_price", precision=10, scale=2) private BigDecimal totalPrice;
    public Long getId(){return id;}
    public Customer getCustomer(){return customer;} public void setCustomer(Customer v){customer=v;}
    public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public LocalDate getOrderDate(){return orderDate;} public void setOrderDate(LocalDate v){orderDate=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public BigDecimal getTotalPrice(){return totalPrice;} public void setTotalPrice(BigDecimal v){totalPrice=v;}
}
