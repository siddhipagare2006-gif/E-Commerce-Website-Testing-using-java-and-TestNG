
package com.main;

public class Products {

    // View Products
    public String viewProducts() {
        return "Laptop, Mobile, Headphones";
    }

    // Search Product
    public boolean searchProduct(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            return false;
        }

        return viewProducts().toLowerCase()
                .contains(productName.toLowerCase());
    }

    // Check Availability
    public boolean checkAvailability(String productName) {
        return searchProduct(productName);
    }

    // Get Product Price
    public double getProductPrice(String productName) {

        if (productName == null) {
            return 0.0;
        }

        if (productName.equalsIgnoreCase("Laptop")) {
            return 50000.0;
        }
        else if (productName.equalsIgnoreCase("Mobile")) {
            return 20000.0;
        }
        else if (productName.equalsIgnoreCase("Headphones")) {
            return 2000.0;
        }
        else {
            return 0.0;
        }
    }

    // Validate Product
    public boolean validateProduct(String productName) {

        return productName != null
                && !productName.trim().isEmpty()
                && searchProduct(productName);
    }
}
