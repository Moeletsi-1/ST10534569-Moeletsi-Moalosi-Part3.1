/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author moele
 */
public class LoginTest {
    
    public LoginTest() {
    }

    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        
        String phone = "+27838968976";
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String firstname = "Kyle";
        String lastname = "Johnson";
        
        Login instance = new Login();
        
        String expResult = "Registration Successful: User has been successfully registered."; 
        String result = instance.registerUser(phone, username, password, firstname, lastname);
        
        
        assertEquals(expResult, result);
       
    }

    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        
        Login instance = new Login();
        
        boolean expResult = false;
        boolean result = instance.loginUser(username, password);
        
        assertEquals(expResult, result);
    }
   
    @Test
    public void testPhone1() {
        Login login = new Login();
        
        String result = login.registerUser("+27838968976", "kyl_1", "Ch&sec@ke99!", "Kyle", "Johnson");
        
        String expected = "Registration Successful: User has been successfully registered.";
        assertEquals(expected, result);
    }
    @Test
     public void testPhone2() {
        Login login = new Login();
        
        String result = login.registerUser("0838968976", "kyl_1", "Ch&sec@ke99!", "Kyle", "Johnson");
        
        String expected = "Registration Failed: Cellphone number incorrectly formatted or does not contain international code.";
        assertEquals(expected, result);
     }


    @Test
    public void testPasswordValidation1() {
        Login login = new Login();

        String result = login.registerUser ("+27838968976", "kyl_1", "Ch&sec@ke99!", "Kyle", "Johnson");
        String expected = "Registration Successful: User has been successfully registered.";
        
        assertEquals(expected, result);
    }
     @Test
    public void testPasswordValidation2() {
        Login login = new Login();

        String result = login.registerUser ("+27838968976", "kyl_1", "password", "Kyle", "Johnson");
        String expected = "Registration Failed: Password is incorrectly formatted; please ensure that the password must at least contain 8 characters, a capital letter, a number, and special character.";
        
        assertEquals(expected, result);
    }


    @Test
    public void testUsernameValidation1() {
        Login login = new Login();
                
        String result = login.registerUser("+27838968976", "kyl_1", "Ch&sec@ke99!", "Kyle", "Johnson");
        String expected = "Registration Successful: User has been successfully registered.";
        
        assertEquals(expected, result);
    }
    @Test
    public void testUsernameValidation2() {
        Login login = new Login();
                
        String result = login.registerUser("+27838968976", "kyle!!!", "Ch&sec@ke99!", "Kyle", "Johnson");
        String expected = "Registration Failed: Username is incorrectly formatted; please ensure that your username include an underscore (_) and must be not be more than 5 characters in length.";
        
        assertEquals(expected, result);


    }
    
}

