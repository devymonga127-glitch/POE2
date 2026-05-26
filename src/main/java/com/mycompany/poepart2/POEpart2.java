/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart2;

/**
 *
 * @author Student
 */
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;


public class POEpart2 {
    class login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String cellNumber;
    
    public void setloginInfo(String userName, String passWord, String cellNumber, String fName, String lName){
            this.username = userName;
            this.password = passWord;
            this.firstName = fName;
            this.lastName = lName;
            this.cellNumber = cellNumber;
    }
    
    
    public boolean checkUserName(String username){
        return username.contains("_")&& username.length()<=5;
    }
    public boolean checkpasswordcomplexity(String password){
        if (password == null || password.length() <8) return false;
        boolean hasUpperCase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c: password.toCharArray()){
        if (Character.isUpperCase(c)) hasUpperCase = true;
        else if(Character.isDigit(c)) hasDigit = true;
        else if (!Character.isLetterOrDigit(c)) hasSpecial = true; 
        
    }
        return hasUpperCase && hasDigit && hasSpecial;
    }
    public boolean checkcellphoneNumber(String cellNumber){
        String Regex = "^\\+27[0-9]{9}$";
        return Pattern.compile(Regex).matcher(cellNumber).matches();
    }
    public String registeruser(){
        if (!checkUserName(username)){
            return "UserName is not correctly formatted; please ensure thatyour UserName contains an underscore and is not";
        } else if (!checkpasswordcomplexity(password)){
            return "password is not correcty formatted; please ensure that the password contains at least eight characters";
        } else if (!checkcellphoneNumber(cellNumber)) {
            return "cell phone number incorrectly formatted or does not contain international code.";
        } else {
            
            return"the condition have been met, and the user has been registred successfully.";
        }
    }
    public boolean loginUser (String enterdUser,String enteredpass){
        return enterdUser.equals(this.username)&& enteredpass.equals(this.password);
    }
    
    public String returnLoginStatus(boolean loginSuccessful){
        if (loginSuccessful){
            return"welcome " + firstName + "," + lastName + "it is great to see you again.";
        } else{
            return "Username or password incorrect,please try ageain.";
        }
    }
}



    // Instance variables
    private final String recipient;
    private final String messageContent;
    private final String messageID;
    private final int messageCount;

    
    private static final List<POEpart2> sentMessages = new ArrayList<>();
    private static int totalGlobalMessages = 0;

    public POEpart2(String recipient, String messageContent, int count) {
        this.recipient = recipient;
        this.messageContent = messageContent;
        this.messageCount = count;

       
        Random rand = new Random();
        long num = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        this.messageID = String.valueOf(num);
        System.out.println("Message ID generated: <" + this.messageID + ">");
    }

    
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    
    public String checkRecipientCell() {
        if (this.recipient != null && this.recipient.startsWith("+27") && this.recipient.length() == 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    
    public String createMessageHash() {
        if (this.messageID == null || this.messageID.length() < 2) {
            return "00:0:EMPTY";
        }
        
        String firstTwoId = this.messageID.substring(0, 2);

        
        String[] words = this.messageContent.trim().split("\\s+");
        
        
        String firstWord = (words != null && words.length > 0) ? words[0] : "";
        String lastWord = (words != null && words.length > 0) ? words[words.length - 1] : "";

        
        firstWord = firstWord.replaceAll("[^a-zA-Z]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z]", "");
        
               String combinedHash = firstTwoId + ":" + this.messageCount + ":" + firstWord + lastWord;
        return combinedHash.toUpperCase();
    }

    

public String checkMessageLength() {
    if (messageContent.length() <= 250) {
        return "Message ready to send.";
    } else {
        int over = messageContent.length() - 250;
        return "Message exceeds 250 characters by " + over + "; please reduce the size.";
    }
}

public void sentMessage(Scanner input) {
    String lengthCheck = checkMessageLength();
    System.out.println(lengthCheck);
    if (!lengthCheck.equals("Message ready to send.")) {
        return;
    }
    
    String cellCheck = checkRecipientCell();
    System.out.println(cellCheck);
    if (!cellCheck.equals("Cell phone number successfully captured.")) {
        return;
    }

    System.out.println("\nChoose message action choice:");
    System.out.println("1) Send Message");
    System.out.println("2) Disregard Message");
    System.out.println("3) Store Message to send later");
    System.out.print("Choice: ");
    String choice = input.nextLine().trim();

    switch (choice) {
        case "1":
            System.out.println("Message successfully sent.");
            sentMessages.add(this);
            totalGlobalMessages++;
            printMessages();
            break;
        case "2":
            System.out.println("Press 0 to delete the message.");
            break;
        case "3":
            storeMessage();
            System.out.println("Message successfully stored.");
            totalGlobalMessages++;
            break;
        default:
            System.out.println("Unknown command selection applied.");
            break;
    }
}
    
    public void printMessages() {
        System.out.println(this.messageID + ", " + createMessageHash() + ", " + this.recipient + ", " + this.messageContent);
    }

    
    public static int returnTotalMessagess() {
        return totalGlobalMessages;
    }

    
    public void storeMessage() {
        String jsonPayload = "{\n" +
                "  \"MessageID\": \"" + this.messageID + "\",\n" +
                "  \"MessageHash\": \"" + createMessageHash() + "\",\n" +
                "  \"Recipient\": \"" + this.recipient + "\",\n" +
                "  \"Message\": \"" + this.messageContent + "\"\n" +
                "}";

        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(jsonPayload + "\n");
        } catch (IOException e) {
            System.out.println(" processing storage: " + e.getMessage());
        }
    }
}

    
