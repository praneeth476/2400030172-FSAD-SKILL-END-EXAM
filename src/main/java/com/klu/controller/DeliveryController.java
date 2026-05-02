package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.entity.Delivery;
import com.klu.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService service;

    // POST → Add Delivery
    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery)
    {
        return service.addDelivery(delivery);
    }

    // DELETE → Delete Delivery
    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id)
    {
        return service.deleteDelivery(id);
    }
}