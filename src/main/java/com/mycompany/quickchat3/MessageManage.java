/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat3;

/**
 *
 * @author Home
 */
public class MessageManage {
    
    // Part 3: Arrays to store the data (size 50 for safety)
    private String[] messageIDs = new String[50];
    private String[] recipients = new String[50];
    private String[] messages = new String[50];
    private String[] messageHashes = new String[50];
    private String[] statusFlags = new String[50]; // Stores "Sent", "Disregard", or "Stored"
    
    private int count = 0; // Tracks current number of items in arrays

    // Called in Option 1 of QuickChatApp to populate the arrays
    public void addMessage(String id, String rec, String msg, String hash, String flag) {
        if (count < messageIDs.length) {
            messageIDs[count] = id;
            recipients[count] = rec;
            messages[count] = msg;
            messageHashes[count] = hash;
            statusFlags[count] = flag;
            count++;
        }
    }

    // Part 3 Feature: Display the longest message
    public String findLongestMessage() {
        if (count == 0) return "No messages available.";
        
        String longest = "";
        for (int i = 0; i < count; i++) {
            if (messages[i] != null && messages[i].length() > longest.length()) {
                longest = messages[i];
            }
        }
        return "The longest message recorded is: \n\"" + longest + "\"";
    }

    // Part 3 Feature: Search for a message ID
    public String searchByID(String id) {
        for (int i = 0; i < count; i++) {
            if (messageIDs[i] != null && messageIDs[i].equalsIgnoreCase(id)) {
                return "ID Found!\nRecipient: " + recipients[i] + "\nMessage: " + messages[i];
            }
        }
        return "Message ID '" + id + "' not found.";
    }

    // Part 3 Feature: Search for all messages for a specific recipient
    public String searchByRecipient(String rec) {
        StringBuilder result = new StringBuilder("Searching messages for: " + rec + "\n");
        boolean found = false;
        
        for (int i = 0; i < count; i++) {
            if (recipients[i] != null && recipients[i].equals(rec)) {
                result.append("- ").append(messages[i]).append(" [").append(statusFlags[i]).append("]\n");
                found = true;
            }
        }
        
        return found ? result.toString() : "No messages found for this recipient.";
    }

    // Part 3 Feature: Delete using Message Hash
    public String deleteMessage(String hash) {
        for (int i = 0; i < count; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {
                String tempMsg = messages[i];
                
                // We "delete" by setting entries to null so they don't show in reports
                messageHashes[i] = null;
                messages[i] = null;
                messageIDs[i] = null;
                recipients[i] = null;
                
                return "Message: \"" + tempMsg + "\" successfully deleted.";
            }
        }
        return "Error: Hash not found. No message deleted.";
    }

    // Part 3 Feature: Display a full report of everything
    public String generateReport() {
        if (count == 0) return "The report is empty.";
        
        StringBuilder report = new StringBuilder("\n--- QUICKCHAT FULL SYSTEM REPORT ---\n");
        for (int i = 0; i < count; i++) {
            // Only include items that haven't been deleted (where hash is not null)
            if (messageHashes[i] != null) {
                report.append("ID: ").append(messageIDs[i])
                      .append(" | Hash: ").append(messageHashes[i])
                      .append(" | Recipient: ").append(recipients[i])
                      .append(" | Status: ").append(statusFlags[i])
                      .append("\nMsg: ").append(messages[i])
                      .append("\n------------------------------------\n");
            }
        }
        return report.toString();
    }
}
