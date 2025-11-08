package com.pancakelab.repository;

import com.pancakelab.model.Order;

import java.util.List;
import java.util.Optional;

/**
 * This interface defines the contract for storing and retrieving orders from
 * a persistence mechanism. Implementations may use memory, files, or a database.
 */
public interface OrderRepository {
    /**
     * Stores the order or updates the existing entry.
     */
    void save(Order order);

    /**
     * Retrieves an order by its identifier when present.
     */
    Optional<Order> findById(String id);

    /**
     * Returns all orders stored in the repository.
     */
    List<Order> findAll();

    /**
     * Removes an order identified by the given id when present.
     */
    void deleteById(String id);
}