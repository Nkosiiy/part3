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
//login//
    private String username;
    private String password;
    private String cellNumber;
    private Scanner input;

    public Login(Scanner scanner) {//W3Schools → (W3Schools, 2025)
        this.input = scanner;
    }

    public boolean checkUserName(String username){
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password){
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for(int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(Character.isUpperCase(c)) hasCapital = true;
            else if(Character.isDigit(c)) hasNumber = true;
            else if(!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return password.length() >= 8 && hasCapital && hasNumber && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cellNumber){
        return cellNumber.startsWith("+27") && cellNumber.length() == 12;
    }

    public void performRegistration(){
        System.out.println("\n--- Registration ---");

        System.out.print("Enter username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter password: ");
        String passwordInput = input.nextLine();

        System.out.print("Enter cell number (+27...): ");
        String cellInput = input.nextLine();

        if(!checkUserName(usernameInput)){
            System.out.println("Username incorrect: must contain '_' and <=5 chars.");
            return;
        }
        if(!checkPasswordComplexity(passwordInput)){
            System.out.println("Password incorrect: min 8 chars, capital, number, special char.");
            return;
        }
        if(!checkCellPhoneNumber(cellInput)){
            System.out.println("Cell number incorrect: must start with +27 and be 12 chars long.");
            return;
        }

        this.username = usernameInput;
        this.password = passwordInput;
        this.cellNumber = cellInput;

        System.out.println("Registration successful!");
    }

    public boolean loginUser(String usernameInput, String passwordInput){
        return this.username != null && this.username.equals(usernameInput) && this.password.equals(passwordInput);
    }

    public void performLogin(){
        System.out.println("\n--- Login ---");

        System.out.print("Enter username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter password: ");
        String passwordInput = input.nextLine();

        if(loginUser(usernameInput, passwordInput)){
            System.out.println("Welcome " + username + "!");
        } else {
            System.out.println("Username or password incorrect.");
        }
    }

    public String getUsername() {
        return username;
    }
}



  //handles regisration and login for mina//
