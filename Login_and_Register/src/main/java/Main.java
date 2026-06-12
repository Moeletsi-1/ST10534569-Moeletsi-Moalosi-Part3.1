/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author moele
 */

//Reference - Java Guides(YouTude)//
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        Login auth = new Login();   //This creates an instance of the Login class to handle the specific logic for verifying usernames, phone number and passwords.//

        boolean running = true;
        
     // This part is used when users choose if they want to register or login.//   
    
        System.out.println("--- HELLO USER ---");
           while (running) {
            System.out.println("\nPlease select one from the following options:");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.print("Choice: ");
            
            // A switch is used in order to check which option is choosen then it will either display "case 1" or "case 2".//

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    
                    System.out.print("Enter First Name: ");
                    String fName = scanner.nextLine();
                    
                    System.out.print("Enter Last Name: ");
                    String lName = scanner.nextLine();
                    
                    System.out.print("Enter Phone Number (+27...): ");
                    String phone = scanner.nextLine();
                    
                    System.out.print("Enter Username (5 characters, must have _ ): ");
                    String user = scanner.nextLine();
                    
                    System.out.print("Enter Password (8 characters, a capital letter, a number, special character): ");
                    String pass = scanner.nextLine();

                    
                    String regResult = auth.registerUser(phone, user, pass, fName, lName);
                    System.out.println("\n" + regResult);
                    break;

                case "2":
                   
                    System.out.print("Username: ");
                    String loginUser = scanner.nextLine();
                    
                    System.out.print("Password: ");
                    String loginPass = scanner.nextLine();

                    
                    String loginStatus = auth.returnLoginStatus(loginUser, loginPass);
                    System.out.println("\n" + loginStatus);
                                       
                    System.out.println("Welcome to QuickChat.");
 
                   
                    System.out.print("How many messages do you want to send? ");
                    int numMessages;
                    try {
                        numMessages = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Returning to menu.\n");
                        break;
                    }
 
                    boolean chatRunning = true;
                    int msgCount = 0; 
 
                    while (chatRunning) {
 
                        System.out.println("\n--- QUICKCHAT ---");
                        System.out.println("1) Send Messages");
                        System.out.println("2) Show recently sent messages");
                        System.out.println("3) Stored Messages");
                        System.out.println("4) Exit");
                        System.out.print("Enter your choice: ");
                        String chatChoice = scanner.nextLine();
 
                        switch (chatChoice) {
 
                            case "1": 
                                while (msgCount < numMessages) {
                                    msgCount++;
                                    System.out.println("\n--- MESSAGE " + msgCount + " of " + numMessages + " ---");
 
                                   
                                    var msg = new messagemethods(msgCount, scanner);
 
                                    
                                    String cell;
                                    while (true) {
                                        System.out.print("Recipient cell (e.g. +27831234567): ");
                                        cell = scanner.nextLine();
                                        String cellCheck = msg.checkRecipientCell(cell);
                                        System.out.println(cellCheck);
                                        if (cellCheck.equals("Cell number accepted.")) break;
                                    }
                                    msg.setRecipient(cell);
 
                                    
                                    String text;
                                    while (true) {
                                        System.out.print("Message (max 250 chars): ");
                                        text = scanner.nextLine();
                                        if (text.length() > 250) {
                                            System.out.println("Please enter a message of less than 250 characters.");
                                        } else {
                                            System.out.println("Message received.");
                                            break;
                                        }
                                    }
                                    msg.setMessageText(text);
 
                                    
                                    String messageHash = msg.createMessageHash();
 
                                    
                                    System.out.println("\n--- MESSAGE DETAILS ---");
                                    System.out.println("Message ID   : " + msg.getMessageID());
                                    System.out.println("Message Hash : " + messageHash);
                                    System.out.println("Recipient    : " + msg.getRecipient());
                                    System.out.println("Message      : " + msg.getMessageText());
 
                                  
                                    String result = msg.messageSent();
                                    System.out.println(result);
                                }
 
                                
                                System.out.println("\nAll messages have been entered.");
                                System.out.println(messagemethods.printMessages());
                                System.out.println("Total messages sent: " + messagemethods.returnTotalMessages());
                                chatRunning = false;
                                break;
 
                            case "2": 
                                System.out.println(messagemethods.printMessages());
                                System.out.println(messagemethods.printMessages());
                                System.out.println("Total messages sent: " + messagemethods.returnTotalMessages());
                                chatRunning = false;
                                break;
                                // USED A SCANNER TO IMPORT THE INFORMATION FROM THE STOREMESSAGEMENU CLASS
                                case "3": 
                                storedMessageMenu.show(scanner);
                                break;
                            
                                case "4":
                                    
                                
                            default:
                                System.out.println("Please enter 1, 2, or 3.");
                        }
                    }
                    break; 
 
                default:
                    System.out.println("Select from these options: 1 or 2");
            }
        }
        scanner.close();
    }
}

