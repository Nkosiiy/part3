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

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in); //scanner for user input
        Login user = new Login(); //our helper class for login and registration
        int option = 0; //initialize menu choice

        System.out.println("Hi there! Welcome to the Chat App!");

        while(option != 3){ //main menu loop
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Please enter your choice: ");
            option = userInput.nextInt();
            userInput.nextLine(); //consume newline

            switch(option){
                case 1:
                    System.out.println("\nYou chose: Register");
                    user.performRegistration(); //call registration method
                    break;
                case 2:
                    System.out.println("\nYou chose: Login");
                    user.performLogin(); //call login method
                    break;
                case 3:
                    System.out.println("\nExiting Chat App... Bye!");
                    break;
                default:
                    System.out.println("\nInvalid option. Please choose 1, 2, or 3.");
                    break;
            }
        }

        userInput.close(); //close scanner
    }
}
