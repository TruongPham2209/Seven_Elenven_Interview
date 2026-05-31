package com.example.shopping.service;

import com.example.shopping.dto.CartDTO;
import jakarta.servlet.http.HttpSession;

/**
 * Service interface for managing session-based shopping cart operations.
 */
public interface CartService {

    /**
     * Retrieves the shopping cart from the HTTP session.
     * Creates a new cart if one does not exist in the session.
     *
     * @param session the current HTTP session
     * @return the CartDTO containing current items
     */
    CartDTO getCart(HttpSession session);

    /**
     * Adds a product to the shopping cart.
     * If the product is already in the cart, increments its quantity.
     *
     * @param session   the current HTTP session
     * @param productId the ID of the product to add
     * @param quantity  the quantity to add
     * @throws com.example.shopping.exception.ResourceNotFoundException if the product is not found
     */
    void addToCart(HttpSession session, Long productId, int quantity);

    /**
     * Updates the quantity of a product in the shopping cart.
     *
     * @param session   the current HTTP session
     * @param productId the ID of the product to update
     * @param quantity  the new quantity to set
     */
    void updateCartQuantity(HttpSession session, Long productId, int quantity);

    /**
     * Removes a product from the shopping cart.
     *
     * @param session   the current HTTP session
     * @param productId the ID of the product to remove
     */
    void removeFromCart(HttpSession session, Long productId);

    /**
     * Clears all items from the shopping cart in the session.
     *
     * @param session the current HTTP session
     */
    void clearCart(HttpSession session);
}
