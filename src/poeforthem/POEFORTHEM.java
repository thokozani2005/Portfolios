/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poeforthem;

/**
 *
 * @author mlamb
 */
public class POEFORTHEM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Login loginSystem = new Login();
        
        System.out.println("WELCOME! PLEASE ENTER YOUR DETAILS TO REGISTER");
        loginSystem.register();
        
        System.out.println("\n*********** LOGIN ************");
        loginSystem.login();
    }
    
}
