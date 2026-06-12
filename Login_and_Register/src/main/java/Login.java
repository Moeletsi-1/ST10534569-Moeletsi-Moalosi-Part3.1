/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author moele
 */ 

// Reference list - OpenAI, Stack Overflow, and Grok AI.//

import java.util.ArrayList;

public class Login {
    private ArrayList<User> registeredUsers = new ArrayList<>();
    // This method makes sure that the phone number has an international codethat starts with +27... and it's only 9 numbers, to get this code I used Grok AI.//
    boolean isValidPhone(String phone) {
        return phone.matches("^\\+27[0-9]{9}$");
    }
    // The username method checks if it has an undescore and it's only 5 characters long, the code is from Stack Overflow.//
    private boolean isUsernameValid(String username) {
        return username.length() <= 5 && username.contains("_");
    }
    //This method checks if the password strong enough to not get hacked.//
    private boolean isPasswordStrong(String password) {
        if (password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        String specials = "@!#$%-+^&*()";
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (specials.contains(String.valueOf(c))) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }
    //This method is used when users register to check if the details enter meet the requirements.//
    public String registerUser(String phone, String username, String password,String firstname, String lastname) {
        
        if (!isValidPhone(phone)) {
            return "Registration Failed: Cellphone number incorrectly formatted or does not contain international code.";
        }
       
        if (!isUsernameValid(username)) {
            return "Registration Failed: Username is incorrectly formatted; please ensure that your username include an underscore (_) and must be not be more than 5 characters in length.";
        }
      
        if (!isPasswordStrong(password)) {
            return "Registration Failed: Password is incorrectly formatted; please ensure that the password must at least contain 8 characters, a capital letter, a number, and special character.";
        }

        User newUser = new User(phone, username, password, firstname, lastname);
        registeredUsers.add(newUser);
        
        return "Registration Successful: User has been successfully registered.";
    }
    // Loogin user method is just to verify if the login details are correct.//
    public boolean loginUser(String username, String password) {
        
        for (User u : registeredUsers) {
            
            if (u.getUsername().equals(username) && u.verifyPassword(password)) {
                System.out.println("Login Successful.");
                return true;
            }
        }
        
        System.out.println("Login Failed.");
        return false;
    }

    public String returnLoginStatus(String enteredUser, String enteredPass) {
        boolean isSuccess = loginUser(enteredUser, enteredPass);

        if (isSuccess) {
            return "Welcome back it's great to see you again.";
        } else {
            return "Login Failed: The username or password you entered is incorrect.";
        }
    }
      

}

    

