package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducts;

    private String nume;
    private String descriere;
    private Double pretStandard;

    // --- GENERATE MANUAL (Constructor, Getters, Setters) ---

    public Product() {} // Constructor gol necesar pentru JPA

    public Integer getIdProducts() { return idProducts; }
    public void setIdProducts(Integer idProducts) { this.idProducts = idProducts; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public String getDescriere() { return descriere; }
    public void setDescriere(String descriere) { this.descriere = descriere; }

    public Double getPretStandard() { return pretStandard; }
    public void setPretStandard(Double pretStandard) { this.pretStandard = pretStandard; }
}