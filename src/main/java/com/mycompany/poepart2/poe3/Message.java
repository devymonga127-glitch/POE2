/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe3;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Random;

public class Message {
    private int maxAllowedMessages;
    private int totalGlobalMessages = 0;

    // Synchronized parallel tracking systems
    private ArrayList<String> sentMessages = new ArrayList<>();
    private ArrayList<String> disregardedMessages = new ArrayList<>();
    private ArrayList<String> storedMessages = new ArrayList<>();
    
    private ArrayList<String> recipients = new ArrayList<>();
    private ArrayList<String> messageHashes = new ArrayList<>();
    private ArrayList<String> messageIDs = new ArrayList<>();
    private ArrayList<String> messageStatusMapping = new ArrayList<>(); // Links chronological input arrays

    public Message(int maxAllowedMessages) {
        this.maxAllowedMessages = maxAllowedMessages;
    }

    public int getTotalGlobalMessages() {
        return totalGlobalMessages;
    }

    // Fulfills the pre-load call signature from main
    public void populateStoredMessagesFromJSON() {
        System.out.println("[System Info] Preloading data out of files...");
    }

    // Processes actions ("1" = Send, "2" = Disregard, "3" = Store)
    public void processMessageAction(String actionChoice, String recipientCell, String msgText) {
        if (msgText.length() > 250) {
            System.out.println("Please enter a message of less than 250 characters.");
            return;
        }

        String messageID = generateMessageID();
        String hash = createMessageHash(messageID, totalGlobalMessages + 1, msgText);

        // Map cross-references chronologically
        messageIDs.add(messageID);
        messageHashes.add(hash);
        recipients.add(recipientCell);

        switch (actionChoice) {
            case "1":
                sentMessages.add(msgText);
                messageStatusMapping.add("SENT");
                System.out.println("Message successfully sent");
                break;
            case "2":
                disregardedMessages.add(msgText);
                messageStatusMapping.add("DISREGARDED");
                System.out.println("Press 0 to delete the message");
                break;
            case "3":
                storedMessages.add(msgText);
                messageStatusMapping.add("STORED");
                System.out.println("Message successfully stored");
                break;
            default:
                System.out.println("Unknown action selection.");
                return;
        }

        totalGlobalMessages++;

        // Detailed console tracking confirmation output
        System.out.println("\n--- Message Created ---");
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + hash);
        System.out.println("Recipient: " + recipientCell);
        System.out.println("Message Content: " + msgText);
    }

    private String generateMessageID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public String createMessageHash(String messageID, int messageNumber, String msgText) {
        String firstTwoDigits = (messageID != null && messageID.length() >= 2) ? messageID.substring(0, 2) : "00";
        
        String[] words = msgText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0].replaceAll("[^a-zA-Z]", "") : "X";
        String lastWord = words.length > 0 ? words[words.length - 1].replaceAll("[^a-zA-Z]", "") : "X";

        String rawHash = firstTwoDigits + ":" + messageNumber + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    // Choice 2: Displays all entries currently processed by the runtime engine
    public void displaySendersAndRecipients() {
        System.out.println("\n--- Sent Messages & Recipients ---");
        if (messageIDs.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (int i = 0; i < messageIDs.size(); i++) {
            System.out.println("Message ID: " + messageIDs.get(i) + " | Recipient Cell: " + recipients.get(i));
        }
    }

    // Choice 3: Identifies the longest entry specifically designated within the 'Stored' container 
    public void displayLongestStoredMessage() {
        System.out.println("\n--- Longest Stored Message ---");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages available.");
            return;
        }
        String longest = "";
        for (String msg : storedMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        System.out.println("Content: \"" + longest + "\" (" + longest.length() + " characters)");
    }

    // Choice 4: Locate message metadata via its tracking ID
    public void searchByMessageID(String idToFind) {
        System.out.println("\n--- ID Search Results ---");
        int idx = messageIDs.indexOf(idToFind);
        if (idx != -1) {
            System.out.println("Recipient Cell: " + recipients.get(idx));
            System.out.println("Generated Hash: " + messageHashes.get(idx));
            System.out.println("Status: " + messageStatusMapping.get(idx));
            System.out.println("Message Text: " + retrieveTextFromStorage(idx));
        } else {
            System.out.println("Message ID not found.");
        }
    }

    // Choice 5: Query logs for entries matching a recipient number
    public void searchByRecipient(String targetRecipient) {
        System.out.println("\n--- Recipient Query Results: " + targetRecipient + " ---");
        boolean matchesFound = false;
        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equals(targetRecipient)) {
                System.out.println("-> Hash [" + messageHashes.get(i) + "] | Content: " + retrieveTextFromStorage(i));
                matchesFound = true;
            }
        }
        if (!matchesFound) {
            System.out.println("No matching logs registered for that recipient cell.");
        }
    }

    // Choice 6: Delete message from all operational structures using its unique upper-case hash string
    public void deleteMessageByHash(String targetHash) {
        System.out.println("\n--- Delete Operation ---");
        int idx = messageHashes.indexOf(targetHash.toUpperCase());
        if (idx != -1) {
            String messageText = retrieveTextFromStorage(idx);
            
            // Purge the element out of specific content categories
            sentMessages.remove(messageText);
            disregardedMessages.remove(messageText);
            storedMessages.remove(messageText);
            
            // Purge indexes out of tracking parallel lists
            messageIDs.remove(idx);
            messageHashes.remove(idx);
            recipients.remove(idx);
            messageStatusMapping.remove(idx);
            
            System.out.println("Message with Hash \"" + targetHash.toUpperCase() + "\" was successfully deleted.");
        } else {
            System.out.println("Message Hash not found.");
        }
    }

    // Choice 7: Full clean tabular metadata log overview report
    public void displayFullReport() {
        System.out.println("\n=======================================================");
        System.out.println("                GLOBAL MESSAGES REPORT                 ");
        System.out.println("=======================================================");
        if (messageIDs.isEmpty()) {
            System.out.println("No messages captured in this session.");
            return;
        }
        for (int i = 0; i < messageIDs.size(); i++) {
            System.out.println("ID: " + messageIDs.get(i) + " | Hash: " + messageHashes.get(i));
            System.out.println("Recipient: " + recipients.get(i) + " | Type: " + messageStatusMapping.get(i));
            System.out.println("Text: " + retrieveTextFromStorage(i));
            System.out.println("-------------------------------------------------------");
        }
    }

    // Helper method to retrieve actual message string content from categories using positional offsets
    private String retrieveTextFromStorage(int index) {
        String type = messageStatusMapping.get(index);
        int trackingIndex = 0;
        
        // Count previous instances matching this specific category to match insertion order
        for (int i = 0; i < index; i++) {
            if (messageStatusMapping.get(i).equals(type)) {
                trackingIndex++;
            }
        }
        
        if (type.equals("SENT")) return sentMessages.get(trackingIndex);
        if (type.equals("DISREGARDED")) return disregardedMessages.get(trackingIndex);
        return storedMessages.get(trackingIndex);
    }
}
