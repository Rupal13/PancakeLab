package com.pancakelab.repository;

import com.pancakelab.model.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This class provides an in-memory implementation of the repository contract
 * using a synchronized map so that basic operations remain safe for simple
 * concurrent access in a single JVM process.
 */
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> store = new ConcurrentHashMap<>();

    /**
     * Saves or replaces the provided order in the internal store.
     */
    @Override
    public void save(Order order) {
        store.put(order.getId(), order);
    }

    /**
     * Looks up an order by id from the internal store.
     */
    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    /**
     * Returns a snapshot list of all orders currently stored.
     */
    @Override
    public List<Order> findAll() {
        return new ArrayList<>(store.values());
    }

    /**
     * Deletes an order entry by id from the internal store.
     */
    @Override
    public void deleteById(String id) {
        store.remove(id);
    }
}