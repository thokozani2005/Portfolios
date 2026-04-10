/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poeforthem;

import java.util.Scanner;

/**
 *
 * @author mlamb
 */
public class Login extends User{
   private String enteredUsername;
    private String enteredPassword;
    private boolean loggedIn = false;

    public void login() {
        Scanner scanner = new Scanner(System.in);
        
        do {
            System.out.print("Enter username: ");
            enteredUsername = scanner.nextLine();
            System.out.print("Enter password: ");
            enteredPassword = scanner.nextLine();

            if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
                loggedIn = true;
                System.out.println("WELCOME! " + nameOfuser + " " + lastnameOfuser + ", it is great to see you again!");
            } else {
                System.out.println("Username or password is incorrect, please try again.");
            }
        } while (!loggedIn);
    } 
}
