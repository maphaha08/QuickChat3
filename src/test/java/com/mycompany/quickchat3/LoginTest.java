
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat3;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


/**
 *
 * @author Home
 */
public class LoginTest {
   
    // Create an instance of the Login class to test
    Login login = new Login();

    @Test
    public void testUsernameCorrect() {
        // Test Data from your project document
        boolean result = login.checkUserName("kyl_1");
        assertTrue(result);
    }

    @Test
    public void testUsernameIncorrect() {
        boolean result = login.checkUserName("kyle!!!!!!!");
        assertFalse(result);
    }

    @Test
    public void testPasswordSuccess() {
        boolean result = login.checkPasswordComplexity("Ch&&sec@ke99!");
        assertTrue(result);
    }

    @Test
    public void testPasswordFailure() {
        boolean result = login.checkPasswordComplexity("password");
        assertFalse(result);
    }
    
    @Test
    public void testCellNumberSuccess() {
        boolean result = login.checkCellPhoneNumber("+27838968976");
        assertTrue(result);
    }
}


