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
public class User {
    protected String nameOfuser = "";
    protected String lastnameOfuser = "";
    protected String username = "";
    protected String password = "";

    public void register() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name: ");
        nameOfuser = scanner.nextLine();

        System.out.print("Enter lastname: ");
        lastnameOfuser = scanner.nextLine();

        System.out.print("Enter username (must contain underscores and be no longer than 5 characters): ");
        username = scanner.nextLine();
        
        while (!checkUsername()) {
            System.out.print("Enter username (must contain underscores and be no longer than 5 characters): ");
            username = scanner.nextLine();
        }

        System.out.print("Enter your password (at least 8 characters, 1 capital letter, 1 number, and 1 special character): ");
        password = scanner.nextLine();
        
        while (!checkPasswordComplexity()) {
            System.out.print("Enter your password (at least 8 characters, 1 capital letter, 1 number, and 1 special character): ");
            password = scanner.nextLine();
        }

        System.out.println("Your registration is successful!");
    }

    protected boolean checkUsername() {
        return username.contains("_") && username.length() <= 5;
    }

    protected boolean checkPasswordComplexity() {
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecialChar = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasCapital = true;
            if (Character.isDigit(ch)) hasNumber = true;
            if (!Character.isLetterOrDigit(ch)) hasSpecialChar = true;
        }

        return password.length() >= 8 && hasCapital && hasNumber && hasSpecialChar;
    }
}
