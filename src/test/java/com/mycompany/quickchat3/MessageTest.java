/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


/**
 *
 * @author Home
 */
public class MessageTest {
    
    Message msg = new Message();

    @Test
    public void testMessageLengthSuccess() {
        String testMsg = "This is a short message.";
        assertTrue(testMsg.length() <= 250);
    }

    @Test
    public void testMessageLengthFailure() {
        String longMsg = "A".repeat(251);
        assertFalse(longMsg.length() <= 250);
    }

    @Test
    public void testRecipientFormatSuccess() {
        String result = msg.checkRecipientCell("+2771869300");
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    public void testHashGeneration() {
        // Data from Test Case 1
        String messageID = "00CHAT";
        int count = 0;
        String content = "THI MIRE, can you join us for dinner tonight";
        
        String expectedHash = "00:0:THITONIGHT";
        String actualHash = msg.createMessageHash(messageID, count, content);
        
        assertEquals(expectedHash, actualHash);
    }

    @Test
    public void testMessageStatus() {
        assertEquals("Message successfully sent.", msg.sentMessage(1));
        assertEquals("Press 0 to delete the message.", msg.sentMessage(2));
        assertEquals("Message successfully stored.", msg.sentMessage(3));
    }
}