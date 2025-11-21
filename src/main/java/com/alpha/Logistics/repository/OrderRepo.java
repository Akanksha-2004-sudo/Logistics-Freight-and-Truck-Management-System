package com.alpha.Logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.Logistics.entity.Orders;

public interface OrderRepo extends JpaRepository<Orders, Integer> {

}
