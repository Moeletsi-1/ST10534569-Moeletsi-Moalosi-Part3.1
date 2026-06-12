/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author moele
 */
import java.util.Scanner;

public class storedMessageMenu {

    public static void show(Scanner scanner) {
        messagemethods.showMessagesStored(); 
        boolean menuRunning = true;
    // THIS IS THE MENU YOU WILL SEE IF YOU CHOSE THE STORED MESSAGES OPTION
        while (menuRunning) {
            System.out.println("\n--- STORED MESSAGES ---");
            System.out.println("1) Sender & recipient of all stored messages");
            System.out.println("2) Longest message");
            System.out.println("3) Search by message ID");
            System.out.println("4) Search by recipient");
            System.out.println("5) Delete message by hash");
            System.out.println("6) Full message report");
            System.out.println("7) Back to QuickChat menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().toLowerCase().trim();

            switch (choice) {
                case "1":
                    System.out.println(messagemethods.SendersAndRecipients()); break;
                case "2":
                    System.out.println("Longest: " + messagemethods.longestMessage()); break;
                case "3":
                    System.out.print("Enter message ID: ");
                    System.out.println(messagemethods.findID(scanner.nextLine().trim())); break;
                case "4":
                    System.out.print("Enter recipient number: ");
                    System.out.println(messagemethods.findRecipient(scanner.nextLine().trim())); break;
                case "5":
                    System.out.print("Enter message hash: ");
                    System.out.println(messagemethods.removeHash(scanner.nextLine().trim())); break;
                case "6":
                    System.out.println(messagemethods.displayFullReport()); break;
                case "7":
                    menuRunning = false; break;
                default:
                    System.out.println("Invalid choice, enter from 1 to 7.");
            }
        }
    }
}