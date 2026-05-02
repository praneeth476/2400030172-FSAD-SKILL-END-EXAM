package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer>
{

}