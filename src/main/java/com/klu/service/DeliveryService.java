package com.klu.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Delivery;
import com.klu.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repo;

    // Add Delivery
    public Delivery addDelivery(Delivery delivery)
    {
        return repo.save(delivery);
    }

    // Delete Delivery
    public String deleteDelivery(int id)
    {
        Optional<Delivery> obj = repo.findById(id);

        if(obj.isPresent())
        {
            repo.deleteById(id);
            return "Delivery Deleted Successfully";
        }
        else
        {
            return "Delivery ID Not Found";
        }
    }
}