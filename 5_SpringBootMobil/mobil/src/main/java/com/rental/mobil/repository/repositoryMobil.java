package com.rental.mobil.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.rental.mobil.model.Mobil;
import java.util.List;


public interface repositoryMobil extends CrudRepository <Mobil, Integer>{

    public List<Mobil> findByMerk(String merk);
    public List<Mobil> findByHarga(Double harga);

    @Query("SELECT m FROM Mobil m WHERE m.merk=?1 AND m.harga=?2")
    List<Mobil> findByMerkHarga(String merk, double harga);

    @Query("SELECT m FROM Mobil m WHERE m.merk LIKE %?1%")
    List<Mobil> findByKeyword(String merk);
}