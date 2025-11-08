package com.pancakelab.model;

/**
 * This enumeration represents the lifecycle states for an order as it moves
 * from creation through preparation and delivery to a terminal state.
 */
public enum OrderStatus {
    CREATED, PREPARING, DELIVERING, COMPLETED, CANCELLED
}