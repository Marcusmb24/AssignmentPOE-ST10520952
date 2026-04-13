package com.mycompany.assignmentpoe;

import java.util.Scanner;

public class AssignmentPOE {
    
   
    public static void SignUp() {
        System.out.println("\n=== SIGN UP PROCESS ===");
    }
    
    public static void SignIn() {
        System.out.println("\n=== SIGN IN PROCESS ===");
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String firstname, lastname, username, password, phone;
        
        // Prompt and Receiving user inputs
        System.out.print("Enter First Name: ");
        firstname = input.nextLine();
        
        System.out.print("Enter Last Name: ");
        lastname = input.nextLine();
        
        System.out.print("Enter Username: ");
        username = input.nextLine();
        
        System.out.print("Enter Password: ");
        password = input.nextLine();
        
        System.out.print("Enter Phone Number (starting with South African international code (+27)): ");
        phone = input.nextLine();
        
        Login login = new Login(); // Instantiate Login object
        
        boolean validatePhone = login.checkCellPhoneNumber(phone);
        boolean validateUsername = login.checkUserName(username);
        boolean validatePassword = login.checkPasswordComplexity(password);
        
        // Validate Username
        if (validateUsername) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters.");
        }
        
        // Validate Password
        if (validatePassword) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.");
        }
        
        // Validate Phone Number
        if (validatePhone) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }
        
        // Register User
        SignUp();
        System.out.println(login.registerUser(username, password, phone));
        
        // Login Section
        SignIn();
        System.out.print("Enter username to login: ");
        String loginUsername = input.nextLine();
        
        System.out.print("Enter password to login: ");
        String loginPassword = input.nextLine();
        
        System.out.println(login.returnLoginStatus(loginUsername, loginPassword));
        
        input.close();
    }
}

