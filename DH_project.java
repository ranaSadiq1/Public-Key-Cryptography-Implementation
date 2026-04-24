/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dh_project;

import java.util.Scanner;

/**
 *
 * @author felwah
 */
public class DH_project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
        //Prompt user to enter message
        System.out.print("Enter the Message you want to Encrypt: ");
        String Message=input.nextLine();
        System.out.println("");
        //Part 1: Key Exchange
        //Set prime # and primative root
        int prime=23;
        int primative_root=5;
        
        //User 1 key generator (key generator<prime)
        int keyGenerator_1=(int)(Math.random()*prime);
        
        //Calculate user 1 public key 
        int publicKey_1=(int)((Math.pow(primative_root,keyGenerator_1))%prime);
        
        //User 2 key generator (key generator<prime) & user 1 key generator != user 2 key generator 
        int keyGenerator_2=(int)(Math.random()*prime);
        
        while(keyGenerator_1==keyGenerator_2){
        keyGenerator_2=(int)(Math.random()*prime);
        }
         
        //Calculateuser 2 public key 
        int publicKey_2=(int)((Math.pow(primative_root,keyGenerator_2))%prime);
        
        //Calculation of secret key by user 1
        int secretKey_1=(int)((Math.pow(publicKey_2, keyGenerator_1))%prime);
        
         //Calculation of secret key by user 2
        int secretKey_2=(int)((Math.pow(publicKey_1, keyGenerator_2))%prime);
        
        //Check of both users calculated the same shared secret key
        if(secretKey_1==secretKey_2){
            //Print confirmation that the key exchange worked correctly
            System.out.println("Shared secret key established successfully");
            //Print the shared secret key for user 1
            System.out.println("User 1 secret key: "+secretKey_1);
            //Print the shared secret key for user 2
            System.out.println("User 2 secret key: "+secretKey_2);
        }
        else{
            //Print an error message if the keys do not match
            System.out.println("Error. Secret keys do not match.");
        }
        
        //Create a variable to store the encrypted message
        String encryptedMessage="";
        
        //Loop through each character of the original message
        for(int i=0;i<Message.length();i++){
            //Get the currecnt character from the message
            char ch=Message.charAt(i);
            //Encrypt the character using XOR with the shared secret key
            char encryptedChar=(char)(ch^secretKey_1);
            //Add the encrypted character to the encrypted message
            encryptedMessage+=encryptedChar;
        }
        
        //Print the encrypted message
        System.out.println("Encrypted Message: "+encryptedMessage);
        
        //Create a variable to store the decrypted message
        String decryptedMessage="";
        
        //Loop through each character of the encrypted message
        for(int i=0;i<encryptedMessage.length();i++){
            //Get the current encrypted character
            char ch=encryptedMessage.charAt(i);
            //Decrypt the character using XOR with the shared secret key
            char decryptedChar=(char)(ch^secretKey_2);
            //Add the decrypted character to the decrypted message
            decryptedMessage+=decryptedChar;
        }
        
        //Print the decrypted message
        System.out.println("Decrypted Message: "+decryptedMessage);
        
    }
        
        
    }
    

