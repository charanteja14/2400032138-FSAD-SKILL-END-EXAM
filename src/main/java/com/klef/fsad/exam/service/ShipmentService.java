package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService 
{
    @Autowired
    private ShipmentRepository repo;

    // Add Shipment
    public Shipment addShipment(Shipment s)
    {
        if(s.getShipmentId() == null)
            throw new RuntimeException("Shipment ID must not be null");

        return repo.save(s);
    }

    // Update Shipment
    public Shipment updateShipment(Integer id, Shipment s)
    {
        Shipment existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found"));

        existing.setName(s.getName());
        existing.setDate(s.getDate());
        existing.setStatus(s.getStatus());
        existing.setOrigin(s.getOrigin());
        existing.setDestination(s.getDestination());

        return repo.save(existing);
    }
}