package com.klef.shipment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepo extends JpaRepository<Shipment,Integer>
{
}