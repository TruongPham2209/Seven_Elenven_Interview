package com.example.shopping.service;

import com.example.shopping.dto.CartDTO;
import com.example.shopping.dto.OrderDTO;
import com.example.shopping.entity.OrderStatus;
import java.util.List;

/**
 * Service interface defining business operations for order management.
 */
public interface OrderService {

    /**
     * Creates a new customer order based on their cart items and delivery details.
     * Validates and updates product stock quantities.
     *
     * @param orderDTO the customer's contact and delivery information
     * @param cartDTO  the items currently in the cart
     * @return the created OrderDTO
     * @throws com.example.shopping.exception.InsufficientStockException if a product is out of stock
     * @throws IllegalArgumentException if the cart is empty
     */
    OrderDTO createOrder(OrderDTO orderDTO, CartDTO cartDTO);

    /**
     * Retrieves all customer orders in the system.
     *
     * @return a list of OrderDTOs
     */
    List<OrderDTO> getAllOrders();

    /**
     * Retrieves an order by its unique identifier.
     *
     * @param id the ID of the order to retrieve
     * @return the OrderDTO representing the order
     * @throws com.example.shopping.exception.ResourceNotFoundException if the order is not found
     */
    OrderDTO getOrderById(Long id);

    /**
     * Updates the status of an existing order.
     *
     * @param orderId the ID of the order to update
     * @param status  the new status to set
     * @throws com.example.shopping.exception.ResourceNotFoundException if the order is not found
     */
    void updateOrderStatus(Long orderId, OrderStatus status);
}
