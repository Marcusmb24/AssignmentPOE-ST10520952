package com.mycompany.assignmentpoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Login login = new Login();

    @Test
    public void testUsername() {
        // Valid: contains underscore and <= 5 chars
        assertTrue(login.checkUserName("ky_1"));
    }

    @Test
    public void testPassword() {
        // Valid: Capital, lowercase, number, special char, 8+ chars
        assertTrue(login.checkPasswordComplexity("Ch@iN2023"));
    }
}

