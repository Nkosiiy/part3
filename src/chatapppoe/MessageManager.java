/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;

/**
 *
 * @author RC_Student_Lab
 */
//stores everything like disregard...
public class MessageManager {
    MessageStorage storage;
    int messageCount;

    public MessageManager() {
        storage = new MessageStorage(100);
        storage.initializeArrays();
        messageCount = 0;
    }

    public void sendMessage(String recipient, String content, int option) {
        if (messageCount >= storage.Sent_Messages.length) {
            System.out.println("Cannot send more messages. Storage full.");
            return;
        }

        MessaageApp newMsg = new MessaageApp(messageCount + 1);
        newMsg.setRecipient(recipient);
        newMsg.setMessageContent(content);
        newMsg.createMessageHash();

        storage.saveMessageID(newMsg.getMessageID(), messageCount);
        storage.saveHashMessage(newMsg.getMessageHash(), messageCount);

        switch(option){
            case 1: // Send
                storage.Sent_Recipients[messageCount] = recipient;
                storage.Sent_Messages[messageCount] = content;
                System.out.println("Message sent and stored.");
                break;

            case 2: // Disregard
                storage.Disregarded_Recipients[messageCount] = recipient;
                storage.Disregarded_Messages[messageCount] = content;
                System.out.println("Message disregarded.");
                break;

            case 3: // Store
                storage.Stored_Recipients[messageCount] = recipient;
                storage.Stored_Messages[messageCount] = content;
                System.out.println("Message stored.");
                break;

            default: // Invalid
                storage.Disregarded_Recipients[messageCount] = recipient;
                storage.Disregarded_Messages[messageCount] = content;
                System.out.println("Invalid option, message disregarded.");
                break;
        }

        messageCount++;
        newMsg.printMessageDetails();
    }

    public void displayAllSentMessages() {
        System.out.println("\n--- All Sent Messages ---");
        for (int i = 0; i < messageCount; i++) {
            if (!storage.Sent_Messages[i].isEmpty()) {
                System.out.println("ID: " + storage.Message_ID[i] + " | Recipient: " + storage.Sent_Recipients[i] + " | Message: " + storage.Sent_Messages[i]);
            }
        }
    }

    public void displayLongestMessage() {
        String longest = "";
        String recipient = "";
        String id = "";
        for (int i = 0; i < messageCount; i++) {
            if (storage.Sent_Messages[i].length() > longest.length()) {
                longest = storage.Sent_Messages[i];
                recipient = storage.Sent_Recipients[i];
                id = storage.Message_ID[i];
            }
        }
        if (!longest.isEmpty()) {
            System.out.println("\nLongest Sent Message:");
            System.out.println("ID: " + id + " | Recipient: " + recipient + " | Message: " + longest);
        } else {
            System.out.println("No sent messages found.");
        }
    }

    public void searchByMessageID(String searchID) {
        boolean found = false;
        for (int i = 0; i < messageCount; i++) {
            if (storage.Message_ID[i].equals(searchID)) {
                System.out.println("Found Message:");
                System.out.println("Recipient: " + storage.Sent_Recipients[i] + " | Message: " + storage.Sent_Messages[i]);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("No message found with that ID.");
    }

    public void searchByRecipient(String searchRecipient) {
        boolean found = false;
        for (int i = 0; i < messageCount; i++) {
            if (storage.Sent_Recipients[i].equals(searchRecipient)) {
                System.out.println("Found Message ID: " + storage.Message_ID[i] + " | Message: " + storage.Sent_Messages[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No messages found for that recipient.");
    }

    public void deleteByHash(String hashDelete) {
        boolean deleted = false;
        for (int i = 0; i < messageCount; i++) {
            if (storage.Message_Hash[i].equals(hashDelete)) {
                storage.Sent_Recipients[i] = "";
                storage.Sent_Messages[i] = "";
                storage.Message_ID[i] = "";
                storage.Message_Hash[i] = "";
                System.out.println("Message deleted successfully.");
                deleted = true;
                break;
            }
        }
        if (!deleted) System.out.println("No message found with that hash.");
    }

    public void displayFullReport() {
        System.out.println("\n--- Full Message Report ---");
        for (int i = 0; i < messageCount; i++) {
            System.out.println("ID: " + storage.Message_ID[i] + " | Hash: " + storage.Message_Hash[i] + 
                               " | Recipient: " + storage.Sent_Recipients[i] + 
                               " | Sent: " + storage.Sent_Messages[i] + 
                               " | Disregarded: " + storage.Disregarded_Messages[i] + 
                               " | Stored: " + storage.Stored_Messages[i]);
        }
    }
}


