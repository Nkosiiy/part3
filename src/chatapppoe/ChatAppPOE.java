/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapppoe;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */

public class ChatAppPOE {
//using it now //

 //this is my main//

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Login loginSystem = new Login(input);
        MessageManager msgManager = new MessageManager();

        int mainOption = 0;

        System.out.println("Hi there! Welcome to the Chat App!");

        while(mainOption != 3){
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Please enter your choice: ");

            String mainChoice = input.nextLine();
            try {
                mainOption = Integer.parseInt(mainChoice);
            } catch(NumberFormatException e){
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch(mainOption){
                case 1:
                    loginSystem.performRegistration();
                    break;

                case 2:
                    loginSystem.performLogin();

                    if(loginSystem.getUsername() != null){
                        int msgOption = 0;
                        while(msgOption != 8){
                            System.out.println("\n--- Message Menu ---");
                            System.out.println("1. Send Message");
                            System.out.println("2. View All Sent Messages");
                            System.out.println("3. View Longest Sent Message");
                            System.out.println("4. Search Message by ID");
                            System.out.println("5. Search Message by Recipient");
                            System.out.println("6. Delete Message by Hash");
                            System.out.println("7. Full Message Report");
                            System.out.println("8. Logout");
                            System.out.print("Enter your choice: ");

                            String msgChoice = input.nextLine();
                            try{
                                msgOption = Integer.parseInt(msgChoice);
                            } catch(NumberFormatException e){
                                System.out.println("Invalid input. Enter a number.");
                                continue;
                            }

                            switch(msgOption){
                                case 1:
                                    System.out.print("Enter recipient number (+27...): ");
                                    String recipient = input.nextLine();

                                    System.out.print("Enter your message: ");
                                    String content = input.nextLine();

                                    System.out.println("Choose option: 1=Send, 2=Disregard, 3=Store");
                                    int optionChoice = 0;
                                    String optionInput = input.nextLine();

                                    try {
                                        optionChoice = Integer.parseInt(optionInput);
                                    } catch(NumberFormatException e){
                                        System.out.println("Invalid input, message will be disregarded.");
                                        optionChoice = 2;
                                    }

                                    msgManager.sendMessage(recipient, content, optionChoice);
                                    break;

                                case 2:
                                    msgManager.displayAllSentMessages();
                                    break;

                                case 3:
                                    msgManager.displayLongestMessage();
                                    break;

                                case 4:
                                    System.out.print("Enter Message ID to search: ");
                                    String searchID = input.nextLine();
                                    msgManager.searchByMessageID(searchID);
                                    break;

                                case 5:
                                    System.out.print("Enter recipient number to search: ");
                                    String searchRecipient = input.nextLine();
                                    msgManager.searchByRecipient(searchRecipient);
                                    break;

                                case 6:
                                    System.out.print("Enter message hash to delete: ");
                                    String hashDelete = input.nextLine();
                                    msgManager.deleteByHash(hashDelete);
                                    break;

                                case 7:
                                    msgManager.displayFullReport();
                                    break;

                                case 8:
                                    System.out.println("Logging out...");
                                    break;

                                default:
                                    System.out.println("Invalid option. Choose 1-8.");
                                    break;
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting Chat App... Bye!");
                    break;

                default:
                    System.out.println("Invalid option. Choose 1-3.");
                    break;
            }
        }

        input.close();
    }
}

    //GeeksforGeeks. (2025) How to Implement a Simple Chat Application Using Sockets in Java. [online] Available at: https://www.geeksforgeeks.org/simple-chat-application-using-sockets-in-java/
 //(Accessed: 21 November 2025).

//Programiz. (2025) Java Scanner (With Examples). [online] Available at: https://www.programiz.com/java-programming/scanner
 //(Accessed: 21 November 2025).

//W3Schools. (2025) Java User Input (Scanner class). [online] Available at: https://www.w3schools.com/java/java_user_input.asp
 //(Accessed: 21 November 2025).
//https://github.com/Nkosiiy/part3.git// lnk to poe