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

    private String username;
    private String password;
    private String cellNumber;

    Scanner input = new Scanner(System.in); //scanner for registration/login

    //check username format
    public boolean checkUserName(String username){
        if(username.contains("_") && username.length() <= 5){
            return true;
        } else {
            return false;
        }
    }

    //check password complexity
    public boolean checkPasswordComplexity(String password){
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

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

        if(password.length() >= 8 && hasCapital && hasNumber && hasSpecial){
            return true;
        } else {
            return false;
        }
    }

    //check cellphone format
    public boolean checkCellPhoneNumber(String cellNumber){
        //small student error: length set to 11 instead of 12
        if(cellNumber.startsWith("+27") && cellNumber.length() == 11){
            return true;
        } else {
            return false;
        }
    }

    //registration method
    public void performRegistration(){
        System.out.println("\n--- Registration ---");
        System.out.print("Enter your username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter your password: ");
        String passwordInput = input.nextLine();

        System.out.print("Enter your cell number (+27...): ");
        String cellInput = input.nextLine();

        if(!checkUserName(usernameInput)){
            System.out.println("Username is not correctly formatted, must have underscore and <=5 characters");
            return;
        }
        if(!checkPasswordComplexity(passwordInput)){
            System.out.println("Password is not correctly formatted, must have 8 chars, capital, number and special char");
            return;
        }
        if(!checkCellPhoneNumber(cellInput)){
            System.out.println("Cell number is incorrect, must start with +27 and be 11 characters long");
            return;
        }

        username = usernameInput;
        password = passwordInput;
        cellNumber = cellInput;

        System.out.println("Registration successful. Cell number saved.");
    }

    //login check
    public boolean loginUser(String usernameInput, String passwordInput){
        if(this.username != null && this.username.equals(usernameInput) && this.password.equals(passwordInput)){
            return true;
        } else {
            return false;
        }
    }

    //login method
    public void performLogin(){
        System.out.println("\n--- Login ---");
        System.out.print("Enter username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter password: ");
        String passwordInput = input.nextLine();

        boolean loginSuccess = loginUser(usernameInput, passwordInput);

        if(loginSuccess){
            System.out.println("Welcome UserFirstName UserLastName, it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
    }

    boolean performRegistration(String kamogelo, String pass123, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    boolean PerformRegistration(String nkosi114, String pass123, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
