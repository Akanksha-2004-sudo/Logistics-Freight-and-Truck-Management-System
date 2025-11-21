package com.alpha.Logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.Logistics.entity.Carrier;

@Repository
public interface CarrierRepo extends JpaRepository<Carrier, Integer>{

}
