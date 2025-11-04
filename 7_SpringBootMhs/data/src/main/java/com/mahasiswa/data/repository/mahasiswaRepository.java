package com.mahasiswa.data.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.mahasiswa.data.model.mahasiswa;

public interface mahasiswaRepository extends MongoRepository<mahasiswa, String> {
    
}