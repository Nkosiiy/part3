/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to edit this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package chatapppoe;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Login {

    public String username;
    public String password;
    public String cellNumber;

    Scanner input = new Scanner(System.in); // scanner for registration/login

    // Check username format
    public boolean checkUserName(String username){
        return username.contains("_") && username.length() <= 5;
    }

    // Check password complexity
    public boolean checkPasswordComplexity(String password){
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;//from chat gpt

        for(int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(Character.isUpperCase(c)){
                hasCapital = true;
            } else if(Character.isDigit(c)){
                hasNumber = true;
            } else if(!Character.isLetterOrDigit(c)){
                hasSpecial = true;
            }
        }

        return password.length() >= 8 && hasCapital && hasNumber && hasSpecial;
    }

    // Check cellphone format
    public boolean checkCellPhoneNumber(String cellNumber){
        // SA number must start with +27 and be 12 characters long
        return cellNumber.startsWith("+27") && cellNumber.length() == 12;
    }

    // Registration method
    public void performRegistration(){
        System.out.println("\n--- Registration ---");

        System.out.print("Enter your username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter your password: ");
        String passwordInput = input.nextLine();

        System.out.print("Enter your cell number (+27...): ");
        String cellInput = input.nextLine();

       // my process 
        if(!checkUserName(usernameInput)){
            System.out.println("Username is not correctly formatted, must have underscore and <=5 characters");
            return;
        }
        if(!checkPasswordComplexity(passwordInput)){
            System.out.println("Password is not correctly formatted, must have 8 chars, capital, number and special char");
            return;
        }
        if(!checkCellPhoneNumber(cellInput)){
            System.out.println("Cell number is incorrect, must start with +27 and be 12 characters long");
            return;
        }

        // Save registration info
        username = usernameInput;
        password = passwordInput;
        cellNumber = cellInput;

        System.out.println("Registration successful. Cell number saved.");
    }

    //  my Login check
    public boolean loginUser(String usernameInput, String passwordInput){
        return this.username != null && this.username.equals(usernameInput) && this.password.equals(passwordInput);
    }

    //  my Login method
    public void performLogin(){
        System.out.println("\n--- Login ---");

        System.out.print("Enter username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter password: ");
        String passwordInput = input.nextLine();

        boolean loginSuccess = loginUser(usernameInput, passwordInput);

        if(loginSuccess){
            System.out.println("Welcome " + username + ", it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
    }
}
