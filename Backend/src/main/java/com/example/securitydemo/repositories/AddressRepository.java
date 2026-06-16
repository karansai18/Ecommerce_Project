package com.example.securitydemo.repositories;

import com.example.securitydemo.model.Address;
// import com.example.securitydemo.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}