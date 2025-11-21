/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapppoe;

/**
 *
 * @author RC_Student_Lab
 */
public class MessageStorage {
   
//did it myself
    //stores message info
    String[] Sent_Messages;
    String[] Sent_Recipients;
    String[] Disregarded_Messages;
    String[] Disregarded_Recipients;
    String[] Stored_Messages;
    String[] Stored_Recipients;
    String[] Message_Hash;
    String[] Message_ID;

    int count;

    public MessageStorage(int size){
        count = size;
        Sent_Messages = new String[size];
        Sent_Recipients = new String[size];
        Disregarded_Messages = new String[size];//Programiz → (Programiz, 2025)
        Disregarded_Recipients = new String[size];
        Stored_Messages = new String[size];
        Stored_Recipients = new String[size];
        Message_Hash = new String[size];
        Message_ID = new String[size];
    }

    public void initializeArrays(){
        for(int i = 0; i < count; i++){
            Sent_Messages[i] = "";
            Sent_Recipients[i] = "";
            Disregarded_Messages[i] = "";
            Disregarded_Recipients[i] = "";
            Stored_Messages[i] = "";
            Stored_Recipients[i] = "";
            Message_Hash[i] = "";
            Message_ID[i] = "";//W3Schools → (W3Schools, 2025)
        }
    }

    public void saveHashMessage(String hash, int index){
        if(index >= 0 && index < count){
            Message_Hash[index] = hash;
        }
    }

    public void saveMessageID(String id, int index){
        if(index >= 0 && index < count){
            Message_ID[index] = id;
        }
    }
}

