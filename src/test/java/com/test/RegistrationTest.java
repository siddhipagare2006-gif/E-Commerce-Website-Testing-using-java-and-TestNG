
package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.main.User;

public class RegistrationTest {

    @Test
    public void validRegistration() {

        User user = new User("Neha", "neha@gmail.com", "123456");

        boolean result = user.registration();

        Assert.assertTrue(result);

        System.out.println("Valid Registration Test Passed");
    }

    @Test
    public void invalidEmail() {

        User user = new User("Neha", "nehagmail.com", "123456");

        boolean result = user.registration();

        Assert.assertFalse(result);

        System.out.println("Invalid Email Test Passed");
    }

    @Test
    public void shortPassword() {

        User user = new User("Neha", "neha@gmail.com", "123");

        boolean result = user.registration();

        Assert.assertFalse(result);

        System.out.println("Short Password Test Passed");
    }
}
