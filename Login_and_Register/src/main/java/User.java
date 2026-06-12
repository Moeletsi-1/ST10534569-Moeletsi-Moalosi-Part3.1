/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author moele
*/

//This class is used for collecting and storing data that users provide in the registration and login.// 
public class User {
    
    private String phoneNumber;
    private String username;
    private String password;
    private String firstname;
    private String lastname;

    public User(String phoneNumber, String username, String password, String firstname, String lastname) {
        this.phoneNumber = phoneNumber;
        this.username = username;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getUsername() {
        return username;
    }
    public String getFirstName() {
        return firstname;
    }
    public String getLastName() {
        return lastname;
    }
    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

} 