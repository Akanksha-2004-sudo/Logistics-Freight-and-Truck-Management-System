package com.alpha.Logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Logistics.entity.Cargo;

public interface CargoRepo extends JpaRepository<Cargo, Integer> {

}
