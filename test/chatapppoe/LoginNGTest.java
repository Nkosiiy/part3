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

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserName() {
        Login obj = new Login(); // create Login instance
        assertTrue(obj.checkUserName("Nkosi@114"), "Username with '_' and <=5 chars should be valid");
        assertFalse(obj.checkUserName("Nkosi"), "Username without '_' should be invalid");
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        Login obj = new Login(); // create Login instance
        assertTrue(obj.checkPasswordComplexity("Pass987!"), "Valid password should return true");
        assertFalse(obj.checkPasswordComplexity("pass"), "Weak password should return false");
    }

    /**
     * Test of checkCellPhoneNumber method, of class Login.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        Login obj = new Login(); 
        assertTrue(obj.checkCellPhoneNumber("+27633798334"), "Valid SA number should return true");
        assertFalse(obj.checkCellPhoneNumber("0633798334"), "Missing country code should return false");
    }

    /**
     * Test of performRegistration method, of class Login.
     */
    @Test
    public void testPerformRegistration() {
        Login obj = new Login(); // create Login instance
        obj.performRegistration(); // call method manually
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        Login obj = new Login(); // create Login instance
        // To test loginUser properly, username and password must be already set
        obj.performRegistration(); // register first (manual input)
        assertTrue(obj.loginUser("Nkosi@114", "Pass987!"), "Login should succeed with correct credentials");
        assertFalse(obj.loginUser("Nkosi@114", "WrongPass"), "Login should fail with wrong password");
    }

    /**
     * Test of performLogin method, of class Login.
     */
    @Test
    public void testPerformLogin() {
        Login obj = new Login(); // create Login instance
        obj.performLogin(); // just to check it runs without errors
    }
    
}
