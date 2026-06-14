/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat3;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Home
 */
class Message {
    private String messageID;
    private String recipient;
    private String messageBody;
    private String messageHash;
    private static int totalMessagesSent = 0;

    // Method to check if Message ID is valid (not more than 10 chars)
    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    // Validates cell number: length <= 10 and must contain a '+' or international code logic
    public String checkRecipientCell(String cell) {
        if (cell.length() <= 11 && cell.contains("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Generates the hash: ID(first 2) : Index : FirstWordLastWord (All Caps)
    public String createMessageHash(String id, int index, String msg) {
        String firstTwo = id.substring(0, 2);
        String[] words = msg.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        
        this.messageHash = (firstTwo + ":" + index + ":" + firstWord + lastWord).toUpperCase();
        return this.messageHash;
    }

    // Logic for sending, disregarding, or storing
    public String sentMessage(int choice) {
        switch (choice) {
            case 1 -> {
                totalMessagesSent++;
                return "Message successfully sent.";
            }
            case 2 -> {
                return "Press 0 to delete the message.";
            }
            case 3 -> {
                return "Message successfully stored.";
            }
            default -> {
                return "Invalid selection.";
            }
        }
    }

    // Formats the output for display
    public String printMessages(String id, String hash, String rec, String msg) {
        return """
               
               --- Message Details ---
               Message ID: """ + id + "\n" +
               "Message Hash: " + hash + "\n" +
               "Recipient: " + rec + "\n" +
               "Message: " + msg + "\n" +
               "-----------------------";
    }

    public int returnTotalMessages() {
        return totalMessagesSent;
    }

    // Research Task: Storing as JSON
    public void storeMessage(String id, String hash, String rec, String msg) {
        String jsonFormat = "{\n" +
                "\"MessageID\": \"" + id + "\",\n" +
                "\"Hash\": \"" + hash + "\",\n" +
                "\"Recipient\": \"" + rec + "\",\n" +
                "\"Message\": \"" + msg + "\"\n" +
                "}";
       
        
        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(jsonFormat + "\n");
            System.out.println("Message successfully stored in JSON file.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving JSON: " + e.getMessage());
        }
    }
}

