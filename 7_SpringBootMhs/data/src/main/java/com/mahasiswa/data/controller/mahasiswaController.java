package com.mahasiswa.data.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mahasiswa.data.model.mahasiswa;
import com.mahasiswa.data.repository.mahasiswaRepository;

@RestController
@RequestMapping(path = "/mahasiswa")
public class mahasiswaController {

    @Autowired
    private mahasiswaRepository mr;

    @PostMapping("/add")
    public boolean addMahasiswa(@RequestBody mahasiswa mhs) {
        mr.insert(mhs);
        return true;
    }

    @GetMapping("/getall")
    public Iterable<mahasiswa> getAllMahasiswa() {
        return mr.findAll();
    }
}