
package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;

import com.main.Products;

public class ProductTest {

    Products product;

    @BeforeClass
    public void beforeClass() {
        System.out.println("================================");
        System.out.println("PRODUCT TESTING STARTED");
        System.out.println("================================");
    }

    @BeforeMethod
    public void beforeTest() {

        System.out.println("================================");
        System.out.println("BEFORE TEST: Product Test Started");

        product = new Products();

        System.out.println("Product Module Initialized");
        System.out.println("================================");
    }

    @Test
    public void testViewProducts() {

        String result = product.viewProducts();

        Assert.assertEquals(result, "Laptop, Mobile, Headphones");

        System.out.println("Available Products: " + result);
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testSearchProduct() {

        Assert.assertTrue(product.searchProduct("Laptop"));

        System.out.println("Searched Product: Laptop");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testInvalidProductSearch() {

        Assert.assertFalse(product.searchProduct("Camera"));

        System.out.println("Searched Product: Camera");
        System.out.println("TestNG Test Status: PASSED");
    }

    @Test
    public void testCheckAvailability() {

        Assert.assertTrue(product.checkAvailability("Mobile"));

        System.out.println("Product: Mobile");
        System.out.println("Availability Status: AVAILABLE");
    }

    @Test
    public void testProductPrice() {

        double price = product.getProductPrice("Laptop");

        Assert.assertEquals(price, 50000.0, 0.01);

        System.out.println("Product Price: Rs. " + price);
    }

    @Test
    public void testInvalidProductPrice() {

        double price = product.getProductPrice("Camera");

        Assert.assertEquals(price, 0.0, 0.01);

        System.out.println("Product Price: Rs. " + price);
    }

    @Test
    public void testValidateProduct() {

        Assert.assertTrue(product.validateProduct("Headphones"));

        System.out.println("Product Validation: SUCCESSFUL");
    }

    @Test
    public void testInvalidProductValidation() {

        Assert.assertFalse(product.validateProduct(""));

        System.out.println("Product Validation: FAILED");
    }

    @AfterMethod
    public void afterTest() {

        System.out.println("AFTER TEST: Product Test Completed");
        System.out.println("Product Module Execution Finished");
        System.out.println("================================");
    }

    @AfterClass
    public void afterClass() {

        System.out.println("================================");
        System.out.println("PRODUCT TESTING COMPLETED");
        System.out.println("================================");
    }
}
