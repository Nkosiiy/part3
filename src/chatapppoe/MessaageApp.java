/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;
import java.util.Random;

/**
 *
 * @author RC_Student_Lab
 */
  
   //coded it my self
public class MessaageApp {

    private String messageID;
    private String messageHash;
    private String recipient;
    private String messageContent;//W3Schools → (W3Schools, 2025)
    private int messageNum;

    public MessaageApp(int messageNum){
        this.messageNum = messageNum;
        this.messageID = generateMessageID();
    }

    private String generateMessageID(){
        Random rnd = new Random();
        return String.format("%010d", rnd.nextInt(1000000000));
    }

    public void setRecipient(String recipient){
        this.recipient = recipient;
    }

    public void setMessageContent(String content){
        this.messageContent = content;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessageContent(){
        return messageContent;
    }

    public String getMessageID(){
        return messageID;
    }

    public String getMessageHash(){
        return messageHash;
    }

    public void createMessageHash(){
        int hash = 0;
        for(int i = 0; i < messageContent.length(); i++){
            hash += (int) messageContent.charAt(i);
        }
        hash += messageNum;
        messageHash = "MSG" + hash;
    }

    public void printMessageDetails(){
        System.out.println("\nMessage Details:");
        System.out.println("Recipient: " + recipient);
        System.out.println("Content: " + messageContent);
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + messageHash);
        System.out.println("----------------------");
    }
}

//end of everything


