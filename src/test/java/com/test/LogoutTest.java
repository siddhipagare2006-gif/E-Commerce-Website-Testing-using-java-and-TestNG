
package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.main.User;

public class LogoutTest {

    User user;

    @BeforeMethod
    public void beforeTest() {

        System.out.println("Before Test: Logout Test Started");

        user = new User("Neha", "neha@gmail.com", "123456");
    }

    @Test
    public void testLogout() {

        boolean result = user.logout();

        Assert.assertTrue(result);

        System.out.println("Logout Successful");
    }

    @AfterMethod
    public void afterTest() {

        System.out.println("After Test: Logout Test Completed");
        System.out.println("------------------------------");
    }
}
