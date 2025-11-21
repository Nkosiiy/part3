/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package chatapppoe;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {

    public LoginNGTest() {
    }

    @Test
    public void testCheckUserName() {
        Login obj = new Login();
        assertTrue(obj.checkUserName("Nk_1"), "Username with '_' and <=5 chars should be valid");
        assertFalse(obj.checkUserName("Nkosi"), "Username without '_' should be invalid");
    }//password checker

    @Test
    public void testCheckPasswordComplexity() {
        Login obj = new Login();
        assertTrue(obj.checkPasswordComplexity("Pass987!"), "Valid password should return true");
        assertFalse(obj.checkPasswordComplexity("pass"), "Weak password should return false");
    }

    @Test
    public void testCheckCellPhoneNumber() {
        Login obj = new Login();
        assertTrue(obj.checkCellPhoneNumber("+27633798334"), "Valid SA number should return true");
        assertFalse(obj.checkCellPhoneNumber("0633798334"), "Missing country code should return false");
    }

    @Test
    public void testLoginUser() {
        Login obj = new Login();
        // set username and password 
        obj.username = "Nk_1";
        obj.password = "Pass987!";

        assertTrue(obj.loginUser("Nk_1", "Pass987!"), "Login should succeed with correct credentials");
        assertFalse(obj.loginUser("Nk_1", "WrongPass"), "Login should fail with wrong password");
    }

    @Test
    public void testPerformRegistrationAndLogin() {
        Login obj = new Login();
        //registration values
        obj.username = "Nk_1";
        obj.password = "Pass987!";
        obj.cellNumber = "+27633798334";//details neded to login

        // Test login with correct and incorrect password
        assertTrue(obj.loginUser("Nk_1", "Pass987!"), "Login should succeed with correct credentials");
        assertFalse(obj.loginUser("Nk_1", "WrongPass"), "Login should fail with incorrect password");
    }
}

