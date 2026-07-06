package com.ecommerce.project.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Orders")
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long OrderId;

    @Email
    @Column(nullable = false)
    private String email;

    @OneToMany(mappedBy = "order",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    private List<OrderItem>  orderItems = new ArrayList<>();

    private LocalDate orderDate;

    private Double totalAmount;

    private String orderStatus;

    @OneToOne
    @JoinColumn(name = "payment_id")
    @JsonManagedReference
    private Payment payment;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;


}
