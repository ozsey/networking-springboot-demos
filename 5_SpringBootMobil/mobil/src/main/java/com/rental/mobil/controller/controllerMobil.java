package com.rental.mobil.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.rental.mobil.model.Mobil;
import com.rental.mobil.repository.repositoryMobil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping(path = "/mobil")
public class controllerMobil {
    @Autowired
    private repositoryMobil rm;

    //? Showroom details (No DB)
    @GetMapping("/showroom")
    @ResponseBody
    public Object getShowroom(){
        Map<String, Object> obj = new HashMap<>();
        obj.put("nama", "Mobilio");
        obj.put("alamat", "Jl. Anggrek");
        return obj;
    }

    //? Add a new Mobil using Request Parameters
    @PostMapping("/add")
    public @ResponseBody boolean addNewMobil(@RequestParam String merk, @RequestParam Double harga){
            Mobil m = new Mobil();
            m.setMerk(merk);
            m.setHarga(harga);
            rm.save(m);
        return true;            
        }

    //? Get all Mobil
    @GetMapping("/getall")
    public @ResponseBody Iterable<Mobil> getAllMobil(){
        return rm.findAll();
    }

    //? Add a new Mobil using Request Body
    @PostMapping("/add2")
    public @ResponseBody boolean addNewMobil2(@RequestBody Mobil mob) {
        rm.save(mob);
        return true;
    }
    
    //? Delete a Mobil by ID
    @DeleteMapping("/delete")
    public @ResponseBody boolean deleteMobil(@RequestParam Integer id) {
        if(rm.existsById(id)){
            rm.deleteById(id);
            return true;
        }else{
            return false;
        }
    }

    //? Update a Mobil by ID using Request Variable and Request Body
    @PutMapping("/{id}/update")
    public @ResponseBody boolean updateMobil(@PathVariable Integer id, @RequestBody Mobil mobBaru) {
        if(rm.existsById(id)){
            Mobil mobLama = rm.findById(id).get();
            mobLama.setId(id);
            mobLama.setMerk(mobBaru.getMerk());
            mobLama.setHarga(mobBaru.getHarga());
            rm.save(mobLama);
            return true;
        }else{
            return false;
        }
    }

    //? Find Mobil by merk
    @PostMapping("/findmerk")
    public @ResponseBody Iterable <Mobil> findBymerk(@RequestParam String merk) {
        return rm.findByMerk(merk);
    }

    //? Find Mobil by harga
    @PostMapping("/findharga")
    public @ResponseBody Iterable <Mobil> findByharga(@RequestParam Double harga) {
        return rm.findByHarga(harga);
    }
    
    //? Find Mobil by merk and harga
    @PostMapping("/findmerkharga")
    public @ResponseBody Iterable <Mobil> findByMerkHarga(@RequestParam String merk, @RequestParam Double harga) {
        return rm.findByMerkHarga(merk, harga);
    }

    //? Find Mobil by keyword
    @PostMapping("/findkeyword")
    public @ResponseBody Iterable <Mobil> findByKeyword(@RequestParam String merk) {
        return rm.findByKeyword(merk);
    }
    
}