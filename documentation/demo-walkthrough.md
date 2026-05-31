# TechStore Application Walkthrough

This document showcases the user experience and administrative capabilities of **TechStore**, a premium e-commerce platform built with Spring Boot, Thymeleaf, and Bootstrap 5. It presents a realistic verification flow from the perspective of both a retail customer and a system administrator.

---

## Customer Purchase Journey

### Step 01: Catalog Landing Page
**Screenshot:** `step01-homepage.png`

*   **Action Performed:** User navigated to the home storefront catalog at `http://localhost:8080/products`.
*   **Expected Result:** The storefront loads with the **TechStore** logo, a dark gradient hero banner offering hardware searches, and a browse-by-category grid.

---

### Step 02: Storefront Catalog Listing
**Screenshot:** `step02-product-list.png`

*   **Action Performed:** User scrolled down to inspect the available inventory catalog.
*   **Expected Result:** The list displays all active products in responsive cards, showing titles, images, stock quantities, and prices with high-fidelity badges (e.g. "Best Seller", "New Arrival").

---

### Step 03: Catalog Search Filtering
**Screenshot:** `step03-browse-products.png`

*   **Action Performed:** User focused the search catalog input field, typed `"Keyboard"`, and clicked the search action button.
*   **Expected Result:** The product list filters instantly to display only relevant keyboard items, showing Keychron keyboards with appropriate matching criteria.

---

### Step 04: Product Detail Page
**Screenshot:** `step04-product-detail.png`

*   **Action Performed:** User clicked the **Details** button on the Keychron Keyboard card to navigate to `/products/8`.
*   **Expected Result:** The detail page renders the product image, price breakdowns, technical specifications, return policies, and stock availability metrics.

---

### Step 05: Add to Cart Action
**Screenshot:** `step05-add-to-cart.png`

*   **Action Performed:** User clicked the quantity increment button to set the purchase quantity to 2, then clicked the **Add to Shopping Cart** button.
*   **Expected Result:** A success confirmation toast notification appears, and the top navbar cart counter updates to show "2" items.

---

### Step 06: Shopping Cart Page
**Screenshot:** `step06-shopping-cart.png`

*   **Action Performed:** User clicked the cart button in the top navbar to navigate to `/cart`.
*   **Expected Result:** The shopping cart page lists the selected Keychron keyboard, displays the item subtotal, itemized unit prices, and estimated grand totals.

---

### Step 07: Cart Quantity Update
**Screenshot:** `step07-update-quantity.png`

*   **Action Performed:** User changed the quantity input to 3 in the cart item row and clicked the update button.
*   **Expected Result:** The cart updates, recalculating totals instantly, and outputs a success notification banner showing the updated price of $267.00.

---

### Step 08: Checkout Shipping Page
**Screenshot:** `step08-checkout-page.png`

*   **Action Performed:** User clicked **Proceed to Checkout** to navigate to `/checkout`.
*   **Expected Result:** The checkout form loads shipping fields on the left and a summary pane containing item thumbnails, free shipping labels, and trust locks on the right.

---

### Step 09: Fill Shipping Information
**Screenshot:** `step09-checkout-form-filled.png`

*   **Action Performed:** User typed their details: Name: `John Doe`, Phone: `+1 (555) 012-3456`, and Address: `123 Main St, Apt 4B, New York, NY 10001`.
*   **Expected Result:** Input fields pass native validation checks without warnings.

---

### Step 10: Place Secure Order
**Screenshot:** `step10-submit-order.png`

*   **Action Performed:** User clicked the **Place Secure Order** button.
*   **Expected Result:** The order form submits, initiating a secure order creation request.

---

### Step 11: Order Success Invoice
**Screenshot:** `step11-order-success.png`

*   **Action Performed:** The browser redirected automatically to `/checkout/success/{id}`.
*   **Expected Result:** The order success page presents a printable receipt block showing the unique order ID (#3), shipping invoice metadata, and an items snapshot.

---

## System Administrator Operations

### Step 12: Admin Orders Dashboard
**Screenshot:** `step12-admin-dashboard.png`

*   **Action Performed:** User clicked the **Admin Dashboard** button in the header and clicked the **Orders** tab in the sidebar.
*   **Expected Result:** The dashboard displays a 4-column card panel showcasing total order count, accumulated store revenue, active customer count, and pending tasks.

---

### Step 13: Admin Product Inventory Catalog
**Screenshot:** `step13-admin-products.png`

*   **Action Performed:** User clicked the **Products** link in the admin sidebar.
*   **Expected Result:** The table-striped catalog list displays current store inventory metrics (IDs, prices, stocks, and actions).

---

### Step 14: Add New Product Form
**Screenshot:** `step14-create-product-form.png`

*   **Action Performed:** User clicked the **Add New Product** button.
*   **Expected Result:** A blank product listing creation form loads, displaying text inputs, price controls, and image URL inputs.

---

### Step 15: Create New Product
**Screenshot:** `step15-product-created.png`

*   **Action Performed:** User filled the form with sample headset details: Name: `TechStore Gaming Headset X1`, Description: `Premium gaming headset with 7.1 surround sound audio and wireless connection.`, Price: `129.99`, Stock: `25`, Image URL: `https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500`. Then clicked **Create Product Listing**.
*   **Expected Result:** The system saves the product, redirects to the catalog list, and displays a success toast: "Product created successfully!".

---

### Step 16: Edit Product Form
**Screenshot:** `step16-edit-product.png`

*   **Action Performed:** User located the new gaming headset and clicked its Edit icon (pencil button).
*   **Expected Result:** The edit form page loads with the headset fields pre-populated.

---

### Step 17: Save Product Updates
**Screenshot:** `step17-product-updated.png`

*   **Action Performed:** User changed the price input value to `119.99` and clicked **Save Product Changes**.
*   **Expected Result:** The updated product saves, returning the user to the catalog list with the success toast: "Product updated successfully!".

---

### Step 18: Order Management List
**Screenshot:** `step18-order-list.png`

*   **Action Performed:** User clicked **Orders** in the sidebar.
*   **Expected Result:** The table-striped order list displays the active customer order (#3) placed by John Doe.

---

### Step 19: Order Detail Invoice View
**Screenshot:** `step19-order-detail.png`

*   **Action Performed:** User clicked the View icon (eye button) next to John Doe's order.
*   **Expected Result:** The administrative invoice detail page opens, presenting fulfillment checklists, delivery address info, and transaction receipts.

---

### Step 22: Empty Cart Landing Page
**Screenshot:** `step22-empty-cart.png`

*   **Action Performed:** User navigated back to the store front and clicked **Cart** with an empty cart.
*   **Expected Result:** An empty cart screen appears showing an empty box vector and a browse catalog button.

---

### Step 23: Delete Product Confirmation Modal
**Screenshot:** `step23-delete-confirmation.png`

*   **Action Performed:** User navigated back to the admin products page and clicked the delete icon (trash bin button) for `TechStore Gaming Headset X1`.
*   **Expected Result:** A custom modal overlay appears, intercepting the action and prompting: *"Are you sure you want to delete TechStore Gaming Headset X1?"*.

---

# Features Demonstrated

*   **Product browsing:** Customer storefront interface featuring clean category cards and dynamic search filters.
*   **Product detail:** Product landing pages showing specification tables, image renderers, and trust points.
*   **Shopping cart:** Responsive order list allowing real-time quantity recalculations and item removals.
*   **Checkout:** Shipping forms with native validation checks and secure transaction highlights.
*   **Order creation:** End-to-end receipt generator displaying invoice numbers.
*   **Product management:** Catalog management panel allowing creating, editing, and deleting inventory items.
*   **Order management:** Administrative tracking panel calculating total revenue, active customers, and transaction histories.
*   **Responsive UI:** Mobile-first layout configurations adapting to varying viewport widths.
*   **Loading states:** Shimmer loader animations providing feedback for page transitions.
*   **Modern UI/UX:** Dark-slate marketing designs, shadow boundaries, card layouts, and custom interactive overlay modules.
