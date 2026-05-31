package com.example.shopping.controller;

import com.example.shopping.dto.CartDTO;
import com.example.shopping.dto.OrderDTO;
import com.example.shopping.dto.ProductDTO;
import com.example.shopping.service.CartService;
import com.example.shopping.service.OrderService;
import com.example.shopping.service.ProductService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerController {

    private final ProductService productService;
    private final OrderService orderService;
    private final CartService cartService;

    public CustomerController(ProductService productService,
                              OrderService orderService,
                              CartService cartService) {
        this.productService = productService;
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String showProducts(
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "8") int size,
            Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<ProductDTO> productPage;

        if (search != null && !search.trim().isEmpty()) {
            productPage = productService.searchProductsByName(search, pageable);
            model.addAttribute("search", search);
        } else {
            productPage = productService.getAllProducts(pageable);
        }

        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", page);
        return "customer/products";
    }

    @GetMapping("/products/{id}")
    public String showProductDetails(@PathVariable("id") Long id, Model model) {
        ProductDTO product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "customer/detail";
    }

    @GetMapping("/checkout")
    public String showCheckoutPage(HttpSession session, Model model) {
        CartDTO cart = cartService.getCart(session);
        if (cart.getItems().isEmpty()) {
            return "redirect:/cart";
        }

        if (!model.containsAttribute("order")) {
            model.addAttribute("order", new OrderDTO());
        }

        model.addAttribute("cart", cart);
        return "customer/checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(
            @Valid @ModelAttribute("order") OrderDTO orderDTO,
            BindingResult bindingResult,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {

        CartDTO cart = cartService.getCart(session);
        if (cart.getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Your cart is empty.");
            return "redirect:/products";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("cart", cart);
            return "customer/checkout";
        }

        try {
            OrderDTO savedOrder = orderService.createOrder(orderDTO, cart);
            cartService.clearCart(session);
            redirectAttributes.addFlashAttribute("successMessage", "Thank you for your order!");
            return "redirect:/checkout/success/" + savedOrder.getId();
        } catch (Exception e) {
            model.addAttribute("cart", cart);
            model.addAttribute("errorMessage", "Could not complete order: " + e.getMessage());
            return "customer/checkout";
        }
    }

    @GetMapping("/checkout/success/{id}")
    public String showOrderSuccess(@PathVariable("id") Long id, Model model) {
        OrderDTO order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        return "customer/order-success";
    }
}
