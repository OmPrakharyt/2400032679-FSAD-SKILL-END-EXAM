package com.klef.shipment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ShipmentApplication implements CommandLineRunner
{
  @Autowired
  ShipmentRepo r;

  public static void main(String[] args)
  {
    SpringApplication.run(ShipmentApplication.class,args);
  }

  public void run(String... args)
  {
    Shipment s=new Shipment();
    s.setId(1);
    s.setName("Laptop");
    s.setDate("2026");
    s.setStatus("Shipped");

    r.save(s);
  }
}