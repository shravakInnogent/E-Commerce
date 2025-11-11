package com.ebuy.model;


import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@Table(name= "address")
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}
