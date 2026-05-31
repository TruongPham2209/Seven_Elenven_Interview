package com.example.shopping.service;

import com.example.shopping.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service interface defining business operations for product management.
 */
public interface ProductService {

    /**
     * Retrieves a paginated list of all products.
     *
     * @param pageable pagination and sorting information
     * @return a page of ProductDTOs
     */
    Page<ProductDTO> getAllProducts(Pageable pageable);

    /**
     * Searches for products with names containing the specified query (case-insensitive) with pagination.
     *
     * @param name     the search query
     * @param pageable pagination and sorting information
     * @return a page of matching ProductDTOs
     */
    Page<ProductDTO> searchProductsByName(String name, Pageable pageable);

    /**
     * Retrieves a product by its unique identifier.
     *
     * @param id the ID of the product to retrieve
     * @return the ProductDTO representing the product
     * @throws com.example.shopping.exception.ResourceNotFoundException if the product is not found
     */
    ProductDTO getProductById(Long id);

    /**
     * Creates and saves a new product.
     *
     * @param productDTO the product data to create
     * @return the created ProductDTO containing the generated ID
     */
    ProductDTO createProduct(ProductDTO productDTO);

    /**
     * Updates an existing product's details.
     *
     * @param id         the ID of the product to update
     * @param productDTO the new product details
     * @return the updated ProductDTO
     * @throws com.example.shopping.exception.ResourceNotFoundException if the product to update is not found
     */
    ProductDTO updateProduct(Long id, ProductDTO productDTO);

    /**
     * Deletes a product by its unique identifier.
     *
     * @param id the ID of the product to delete
     * @throws com.example.shopping.exception.ResourceNotFoundException if the product is not found
     */
    void deleteProduct(Long id);
}
