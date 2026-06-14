/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Home
 */
public class MessageManageTest {
    
    private MessageManage manager;

    public void setUp() {
        // This runs before every test to ensure the arrays are freshly populated
        manager = new MessageManage();

        // Populating with the official Assignment Test Data
        // Message 1
        manager.addMessage("MSG01", "+27834557896", "Did you get the cake?", "MS:01:DIDCAKE", "Sent");
        
        // Message 2
        manager.addMessage("MSG02", "+27838884567", "Where are you? You are late! I have asked you to be on time.", "MS:02:WHERETIME", "Stored");
        
        // Message 3
        manager.addMessage("MSG03", "+27834484567", "Yohoooo, I am at your gate.", "MS:03:YOHOOOOGATE", "Disregard");
        
        // Message 4
        manager.addMessage("MSG04", "0838884567", "It is dinner time !", "MS:04:IT!", "Sent");
        
        // Message 5
        manager.addMessage("MSG05", "+27838884567", "Ok, I am leaving without you.", "MS:05:OKYOU", "Stored");
    }

    @Test
    public void testFindLongestMessage() {
        // According to the test data, Message 2 is the longest string
        String result = manager.findLongestMessage();
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        
        assertTrue(result.contains(expectedLongest));
    }

    @Test
    public void testSearchByID() {
        // Searching for Message 4 (ID: MSG04)
        String result = manager.searchByID("MSG04");
        
        // The rubric expects the recipient and message to be returned
        assertTrue(result.contains("0838884567"));
        assertTrue(result.contains("It is dinner time !"));
    }

    @Test
    public void testSearchByRecipient() {
        // Searching for Recipient +27838884567 (should find Message 2 and Message 5)
        String result = manager.searchByRecipient("+27838884567");
        
        assertTrue(result.contains("Where are you? You are late!"));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }

    @Test
    public void testDeleteMessage() {
        // Using Hash for Message 2
        String hashToDelete = "MS:02:WHERETIME";
        String originalMessage = "Where are you? You are late! I have asked you to be on time.";
        
        // Call the delete method
        String result = manager.deleteMessage(hashToDelete);
        
        // Check if the success message matches the requirement
        assertEquals("Message: \"" + originalMessage + "\" successfully deleted.", result);
        
        // Verify it is truly gone by checking the full report
        String report = manager.generateReport();
        assertFalse("The deleted message should no longer appear in the report", report.contains(originalMessage));
    }

    @Test
    public void testGenerateReport() {
        // This test ensures the full summary is properly formatted
        String report = manager.generateReport();
        
        // Check for specific markers in the report
        assertTrue(report.contains("MSG01"));
        assertTrue(report.contains("DIDCAKE"));
        assertTrue(report.contains("Sent"));
        assertTrue(report.contains("It is dinner time !"));
    }

    private void assertTrue() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertFalse(String the_deleted_message_should_no_longer_appe, boolean contains) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertTrue(boolean contains) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}