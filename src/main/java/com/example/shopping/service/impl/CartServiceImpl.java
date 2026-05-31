package com.example.shopping.service.impl;

import com.example.shopping.dto.CartDTO;
import com.example.shopping.dto.CartItemDTO;
import com.example.shopping.entity.Product;
import com.example.shopping.exception.InsufficientStockException;
import com.example.shopping.exception.ResourceNotFoundException;
import com.example.shopping.repository.ProductRepository;
import com.example.shopping.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of the {@link CartService} interface.
 * Manages CartDTO state stored inside the HTTP Session.
 */
@Service
public class CartServiceImpl implements CartService {

    private static final String CART_SESSION_KEY = "shopping_cart";
    private final ProductRepository productRepository;

    /**
     * Constructs a new CartServiceImpl with required repository.
     *
     * @param productRepository the product database repository
     */
    public CartServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public CartDTO getCart(HttpSession session) {
        CartDTO cart = (CartDTO) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new CartDTO();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    @Override
    public void addToCart(HttpSession session, Long productId, int quantity) {
        if (quantity <= 0) {
            return;
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        CartDTO cart = getCart(session);

        Optional<CartItemDTO> existingItemOpt = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existingItemOpt.isPresent()) {
            CartItemDTO existingItem = existingItemOpt.get();
            int newQuantity = existingItem.getQuantity() + quantity;

            // Check stock
            if (product.getStockQuantity() < newQuantity) {
                throw new InsufficientStockException("Cannot add " + quantity + " more. Only " +
                        product.getStockQuantity() + " units available in stock (Cart already has " +
                        existingItem.getQuantity() + " units).");
            }
            existingItem.setQuantity(newQuantity);
        } else {
            // Check stock
            if (product.getStockQuantity() < quantity) {
                throw new InsufficientStockException("Cannot add " + quantity + " units. Only " +
                        product.getStockQuantity() + " units available in stock.");
            }

            CartItemDTO newItem = CartItemDTO.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .price(product.getPrice())
                    .quantity(quantity)
                    .imageUrl(product.getImageUrl())
                    .build();
            cart.getItems().add(newItem);
        }
    }

    @Override
    public void updateCartQuantity(HttpSession session, Long productId, int quantity) {
        if (quantity <= 0) {
            removeFromCart(session, productId);
            return;
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        // Check stock
        if (product.getStockQuantity() < quantity) {
            throw new InsufficientStockException("Cannot update quantity to " + quantity + ". Only " +
                    product.getStockQuantity() + " units available in stock.");
        }

        CartDTO cart = getCart(session);
        cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst()
                .ifPresent(item -> item.setQuantity(quantity));
    }

    @Override
    public void removeFromCart(HttpSession session, Long productId) {
        CartDTO cart = getCart(session);
        cart.getItems().removeIf(item -> item.getProductId().equals(productId));
    }

    @Override
    public void clearCart(HttpSession session) {
        CartDTO cart = getCart(session);
        cart.getItems().clear();
    }
}
