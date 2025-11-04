package com.gojek.user.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.gojek.user.model.user;

public interface userRepository extends MongoRepository<user, Integer> {

    public List<user> findByNIK(String NIK);

    //Mode JSON
    @Query("{'nama': ?0}")
    List<user> findByNama(String nama);

    @Query(value = "{'nama': ?0, 'email': ?1}", fields = "{'saldo': 1, 'nohp': 1}")
    List<user> findByNamaEmail(String nama, String email);

    @Query(value = "{'saldo': {$gt: ?0, $lt: ?1}}", fields = "{'nama': 1}")
    List<user> findBySaldo(double saldo1, double saldo2);

    public boolean existsByNIK(String NIK);
    public void deleteByNIK(String NIK);

}