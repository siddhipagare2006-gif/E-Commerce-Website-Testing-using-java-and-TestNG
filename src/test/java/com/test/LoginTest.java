
package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.main.User;

public class LoginTest {

    @Test
    public void validLogin() {

        User user = new User("Neha", "neha@gmail.com", "2004");

        boolean result = user.login("Neha", "2004");

        Assert.assertTrue(result);

        System.out.println("Valid Login Test Passed");
    }

    @Test
    public void invalidLogin() {

        User user = new User("Neha", "neha@gmail.com", "2004");

        boolean result = user.login("Neha", "wrong");

        Assert.assertFalse(result);

        System.out.println("Invalid Login Test Passed");
    }
}
