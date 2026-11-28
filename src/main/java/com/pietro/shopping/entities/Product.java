package com.pietro.shopping.entities;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "tb_products")
public class Product implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imgUrl;




}