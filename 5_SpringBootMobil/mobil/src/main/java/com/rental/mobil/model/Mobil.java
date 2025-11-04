package com.rental.mobil.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

//import java.util.Objects;

@Entity
public class Mobil {
    // id (nopol), merk, harga
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer nopol;
    private String merk;
    private Double harga;

    public Integer getId() {
        return nopol;
    }
    public void setId(Integer id) {
        this.nopol = id;
    }
    public String getMerk() {
        return this.merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public Double getHarga() {
        return this.harga;
    }

    public void setHarga(Double harga) {
        this.harga = harga;
    }
}