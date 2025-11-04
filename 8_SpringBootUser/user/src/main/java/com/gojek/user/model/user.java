package com.gojek.user.model;

import org.springframework.data.annotation.Id;

public class user {
    @Id
    private Integer id;
    private String NIK;
    private String nama;
    private String email;
    private String nohp;
    private double saldo;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNIK() {
        return this.NIK;
    }

    public void setNIK(String NIK) {
        this.NIK = NIK;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNohp() {
        return this.nohp;
    }

    public void setNohp(String nohp) {
        this.nohp = nohp;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

}