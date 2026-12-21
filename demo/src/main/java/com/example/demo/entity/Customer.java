package com.example.demo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="customers")
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String fullname;
    @Email @NotBlank @Column(unique=true) private String email;
    @NotBlank private String address;
    @Column(name="password_hash", nullable=false) private String passwordHash;
    @Column(nullable=false) private String role="USER";
    @OneToMany(mappedBy="customer") private List<Order> orders = new ArrayList<>();
    public Long getId(){return id;}
    public String getFullname(){return fullname;} public void setFullname(String v){fullname=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
}
