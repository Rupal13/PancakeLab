package com.pancakelab.service;

import com.pancakelab.factory.PancakeFactory;
import com.pancakelab.model.Order;
import com.pancakelab.model.OrderStatus;
import com.pancakelab.repository.InMemoryOrderRepository;
import com.pancakelab.repository.OrderRepository;
import com.pancakelab.util.OrderLog;

public class PancakeServiceTest {
    public static void main(String[] args) {
        OrderLog.info("PancakeServiceTest...");
        OrderRepository repo = new InMemoryOrderRepository();
        PancakeService service = new PancakeService(repo);

        Order a = service.createOrder("HQ", 101);
        service.addPancakeToOrder(a, PancakeFactory.create("MilkChocolate"));
        service.advanceOrder(a, OrderStatus.PREPARING);
        service.advanceOrder(a, OrderStatus.DELIVERING);
        service.advanceOrder(a, OrderStatus.COMPLETED);
        OrderLog.info("Order a completed: " + a.getId() + "--Building:" + a.getBuilding() + "--Room:" + a.getRoom() + "--Pancakes: " + a.getPancakes());

        Order b = service.createOrder("Annex", 202);
        service.addPancakeToOrder(b, PancakeFactory.create("DarkChocolate"));
        service.cancelOrder(b.getId());
        OrderLog.info("Order b cancelled: " + b.getId() + "--Building:" + b.getBuilding() + "--Room:" + b.getRoom() + "--Pancakes: " + b.getPancakes());


        if (service.getOrder(a.getId()) == null) throw new RuntimeException("getOrder should find a");
        if (service.getOrder("missing") != null) throw new RuntimeException("getOrder should return null for missing");

        if (service.getAllOrders().size() != 2) throw new RuntimeException("Expected 2 total orders");
        if (service.getActiveOrders().size() != 0) throw new RuntimeException("Expected 0 active orders");
    }
}