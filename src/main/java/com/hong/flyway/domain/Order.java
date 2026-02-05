package com.hong.flyway.domain;

import java.io.Serializable; 
import java.util.List;
import java.util.ArrayList;

import java.util.Date;
import java.time.LocalDateTime;

import lombok.Data;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.ManyToMany;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.OneToMany;
// import jakarta.persistence.PrePersist;
// import jakarta.persistence.Table;
import jakarta.persistence.*;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.CreditCardNumber;


@Data
@Entity
@Table(name="orders")
public class Order implements Serializable {
  // private static final long serialVersionUID = 1L;
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Integer id;

  @NotBlank(message="Delivery name is required")
  private String deliveryName;

  @NotBlank(message="Street is required")
  private String deliveryStreet;

  @NotBlank(message="City is required")
  private String deliveryCity;

  // @NotBlank(message="State is required")
  // private String deliveryState;

  // @NotBlank(message="Zip code is required")
  // private String deliveryZip;

  // @CreditCardNumber(message="Not a valid credit card number")
  private String ccNumber;

  // private Date placedAt;
  private LocalDateTime placedAt;  // = LocalDateTime.now();

  // @Pattern(regexp="^(0[1-9]|1[0-2])([\\/])([2-9][0-9])$", message="Must be formatted MM/YY")
  // private String ccExpiration;

  // @Digits(integer=3, fraction=0, message="Invalid CVV")
  // private String ccCVV; 

  // @ManyToMany(targetEntity=Taco.class)
  // private List<Taco> tacos = new ArrayList<>();

  // @OneToMany(cascade = CascadeType.ALL, mappedBy = "order", orphanRemoval = true)
  // private List<Taco> tacos = new ArrayList<>();

  // @ManyToOne
  // private User user; 

  // public void addTaco(Taco taco) {
  //   taco.setOrder(this); 
  //   this.tacos.add(taco);
  // }

  // public void removeTaco(Taco taco) {
  //   // taco.setOrder(null); // ??
  //   this.tacos.remove(taco);
  // }

  @PrePersist
  void placedAt() {
    this.placedAt = LocalDateTime.now(); // new Date();
  }

}
