package com.alpha.Logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Logistics.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Integer>{

}
