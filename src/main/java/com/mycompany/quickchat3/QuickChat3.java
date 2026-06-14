/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat3;

import java.util.Scanner;

/**
 *
 * @author Home
 */
public class QuickChat3 {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        
        // --- Object Initialization ---
        Login loginSystem = new Login();      // From Part 1
        Message msgLogic = new Message();      // From Part 2 (Validation/Hash)
        MessageManage manager = new MessageManage(); // From Part 3 (Arrays/Reports)

        System.out.println("--- WELCOME TO THE QUICKCHAT REGISTRATION ---");

        // --- PART 1: REGISTRATION (Your Original Code) ---
        System.out.print("Enter First Name: ");
        String fName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lName = input.nextLine();

        System.out.print("Create Username (max 5 chars, must have '_'): ");
        String user = input.nextLine();

        System.out.print("Create Password (min 8 chars, 1 capital, 1 number, 1 special): ");
        String pass = input.nextLine();

        System.out.print("Enter Cell Phone Number: ");
        String cell = input.nextLine();

        String regResult = loginSystem.registerUser(user, pass, fName, lName, cell);
        System.out.println("\n" + regResult);

        // Only proceed to login if registration was successful
        if (regResult.equals("User has been registered successfully.")) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Enter Username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter Password: ");
            String loginPass = input.nextLine();

            // LOGIN CHECK
            boolean status = loginSystem.loginUser(loginUser, loginPass);
            System.out.println(loginSystem.returnLoginStatus(status));

            // --- LINKING PART 2 & 3 ---
            // The program only enters this section if the login was successful
            if (status) {
                System.out.println("\nWelcome to QuickChat, " + fName + "!");
                boolean quit = false;

                while (!quit) {
                    System.out.println("\nMAIN MENU:");
                    System.out.println("1) Send Messages");
                    System.out.println("2) Show recently sent messages (Coming Soon)");
                    System.out.println("3) Quit");
                    System.out.println("4) Message Reports & Stored Data (Part 3)");
                    System.out.print("Select an option: ");

                    int menuChoice = input.nextInt();
                    input.nextLine(); // clear buffer
                    switch (menuChoice) {
                        case 1 -> {
                            // --- PART 2: SENDING MESSAGES ---
                            System.out.print("How many messages do you wish to enter? ");
                            int numMessages = input.nextInt();
                            input.nextLine();
                            for (int i = 0; i < numMessages; i++) {
                                String messageID = "MSG" + i; // Auto-generated ID
                                
                                System.out.println("\n--- Entering Message " + (i + 1) + " ---");
                                
                                System.out.print("Recipient Number: ");
                                String rec = input.nextLine();
                                System.out.println(msgLogic.checkRecipientCell(rec));
                                
                                System.out.print("Message (max 250 chars): ");
                                String body = input.nextLine();
                                
                                // Validate length
                                if (body.length() > 250) {
                                    System.out.println("Please enter a message of less than 250 characters.");
                                    i--; // Let them try again
                                    continue;
                                } else {
                                    System.out.println("Message ready to send.");
                                }
                                
                                // Create Hash (Part 2 Logic)
                                String hash = msgLogic.createMessageHash(messageID, i, body);
                                
                                // Choose Status
                                System.out.println("Select Action: 1. Send | 2. Disregard | 3. Store");
                                int action = input.nextInt();
                                input.nextLine();
                                
                                // --- LINKING PART 3: POPULATE ARRAYS ---
                                // We map the numeric choice to a String flag
                                String flag = (action == 1) ? "Sent" : (action == 2) ? "Disregard" : "Stored";
                                
                                // Save to MessageManage arrays
                                manager.addMessage(messageID, rec, body, hash, flag);
                                
                                System.out.println(msgLogic.sentMessage(action));
                                System.out.println(msgLogic.printMessages(messageID, hash, rec, body));
                            }
                        }
                        case 4 -> {
                            // --- PART 3: THE REPORTS MENU ---
                            System.out.println("\n--- REPORTS & STORED DATA ---");
                            System.out.println("a. Display longest message");
                            System.out.println("b. Search for Message ID");
                            System.out.println("c. Search by Recipient");
                            System.out.println("d. Delete using Hash");
                            System.out.println("e. Full Report");
                            System.out.print("Choice: ");
                            String reportChoice = input.nextLine().toLowerCase();
                            switch (reportChoice) {
                                case "a" -> System.out.println(manager.findLongestMessage());
                                case "b" -> {
                                    System.out.print("Enter ID: ");
                                    System.out.println(manager.searchByID(input.nextLine()));
                                }
                                case "c" -> {
                                    System.out.print("Enter Recipient: ");
                                    System.out.println(manager.searchByRecipient(input.nextLine()));
                                }
                                case "d" -> {
                                    System.out.print("Enter Hash: ");
                                    System.out.println(manager.deleteMessage(input.nextLine()));
                                }
                                case "e" -> System.out.println(manager.generateReport());
                                default -> System.out.println("Invalid selection.");
                            }
                        }
                        case 3 -> {
                            quit = true;
                            System.out.println("Exiting QuickChat. Goodbye!");
                        }
                        default -> System.out.println("Coming Soon or Invalid Choice.");
                    }
                }
            }
        }
    }
}