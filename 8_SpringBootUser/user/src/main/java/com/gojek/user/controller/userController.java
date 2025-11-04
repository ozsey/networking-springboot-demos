package com.gojek.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.gojek.user.model.user;
import com.gojek.user.repository.userRepository;

@Controller
@RequestMapping(path="/user")
public class userController {
    @Autowired
    private userRepository ur;

    @PostMapping("/add")
    public @ResponseBody boolean addUser(@RequestBody user u){
        ur.insert(u);
        return true;
    }

    @GetMapping("/getall")
    public @ResponseBody Iterable<user> getUser(){
        return ur.findAll();
    }

    @PostMapping("/getnik")
    public @ResponseBody Iterable<user> getNIK(@RequestParam String nik){
        return ur.findByNIK(nik);
    }
    
    @PostMapping("/getnama")
    public @ResponseBody Iterable<user> getNama(@RequestParam String nama){
        return ur.findByNama(nama);
    }

    @PostMapping("/getnamaemail")
    public @ResponseBody Iterable<user> getNamaEmail(@RequestBody user u){
        return ur.findByNamaEmail(u.getNama(), u.getEmail());
    }

    @PostMapping("/getsaldo")
    public @ResponseBody Iterable<user> getSaldo(@RequestParam double saldo1, @RequestParam double saldo2){
        return ur.findBySaldo(saldo1, saldo2);
    }

    @PutMapping("/update/{nik}")
    public @ResponseBody boolean updateUser(@PathVariable String nik, @RequestBody user uBaru){
        if(ur.existsByNIK(nik)){
            user uLama=ur.findByNIK(nik).getFirst();
            uLama.setNIK(nik);
            uLama.setNama(uBaru.getNama());
            uLama.setEmail(uBaru.getEmail());
            uLama.setNohp(uBaru.getNohp());
            uLama.setSaldo(uBaru.getSaldo());
            ur.save(uLama);
            return true;
        }
        else{
            return false;
        } 
    }

    @DeleteMapping("/delete")
    public @ResponseBody boolean deleteUser(@RequestBody user u){
        if(ur.existsByNIK(u.getNIK())){
            ur.deleteByNIK(u.getNIK());
            return true;
        }
        else{
            return false;
        }
    }

}