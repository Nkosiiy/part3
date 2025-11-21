/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author RC_Student_Lab
 */

public class MessageLoop {
    

public class Messageloop {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to QuickChat!");

        int mainChoice = 0;//Programiz → (Programiz, 2025)

        do {
            System.out.println("\nMain Menu:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Quit");
            System.out.print("Enter choice: ");//(W3Schools, 2025)//
            mainChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (mainChoice == 1) {
                System.out.print("Enter how many messages you want to send: ");
                int numMessages = sc.nextInt();
                sc.nextLine();

                for (int i = 1; i <= numMessages; i++) {
                    System.out.println("\nMessage " + i + ":");

                    // Recipient input
                    String recipient;
                    while (true) {
                        System.out.print("Enter recipient number (+27XXXXXXXXX): ");
                        recipient = sc.nextLine();
                        if (recipient.matches("\\+27\\d{9}")) {
                            System.out.println("Cell phone number successfully captured.");
                            break;
                        } else {
                            System.out.println("Incorrect format. Please include +27 and 9 digits after it.");
                        }
                    }

                    // Message content input
                    String content;
                    while (true) {
                        System.out.print("Enter message (max 250 chars): ");
                        content = sc.nextLine();
                        if (content.length() <= 250) {
                            System.out.println("Message ready to send.");
                            break;
                        } else {
                            int extra = content.length() - 250;
                            System.out.println("Message exceeds 250 characters by " + extra + ". Please reduce size.");
                        }
                    }

                    // Create message object
                    MessaageApp msg = new MessaageApp(i);
                    msg.setRecipient(recipient);
                    msg.setMessageContent(content);
                    msg.createMessageHash();
                    msg.printMessageDetails();

                    // Send/Disregard/Store option
                    System.out.println("Select option: 1) Send  2) Disregard  3) Store");
                    int option = sc.nextInt();
                    sc.nextLine(); // consume newline

                    if (option == 1) {
                        System.out.println("Message successfully sent.");
                    } else if (option == 2) {
                        System.out.println("Message discarded.");
                    } else if (option == 3) {
                        storeMessage(msg);
                    } else {
                        System.out.println("Invalid option. Message discarded by default.");
                    }

                    System.out.println("------------------------------");
                }

            } else if (mainChoice == 2) {
                System.out.println("This feature is still in development. Coming Soon!");
            } else if (mainChoice == 3) {
                System.out.println("Exiting QuickChat. Bye!");
            } else {
                System.out.println("Invalid menu option.");
            }

        } while (mainChoice != 3);

        sc.close();
    }//end

    // Store message to JSON file
    public static void storeMessage(MessaageApp msg) {
        String jsonMsg = "{\n" +
                "  \"messageID\": \"" + msg.getMessageID() + "\",\n" +
                "  \"messageHash\": \"" + msg.getMessageHash() + "\",\n" +
                "  \"recipient\": \"" + msg.getRecipient() + "\",\n" +
                "  \"messageContent\": \"" + msg.getMessageContent() + "\",\n" +
                "  \"status\": \"stored\"\n" +
                "}";

        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(jsonMsg + ",\n");
            System.out.println("Message stored to JSON!");
        } catch (IOException e) {
            System.out.println("Error saving message: " + e.getMessage());
        }
    }
}
}
