/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog.part2;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class PROGPART2 {

    static ArrayList<Message> sentMessages = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to QuickChat.");

        do {
            System.out.println("\n1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch(choice) {
                case 1:
                    sendMessages(input);
                    break;
                case 2:
                    showMessages();
                    break;
                case 3:
                    System.out.println("Exiting QuickChat. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice!= 3);

        input.close();
    }

    static void sendMessages(Scanner input) {
        System.out.print("How many messages do you want to send? ");
        int num = input.nextInt();
        input.nextLine();

        for (int i = 0; i < num; i++) {
            String recipient;

            // Loop until valid number is entered
            while (true) {
                System.out.print("Enter recipient with + and max 10 digits: ");
                recipient = input.nextLine();

                Message temp = new Message(recipient, "");
                String check = temp.checkRecipientCell();
                System.out.println(check);

                if (check.equals("Cell phone number successfully captured.")) {
                    break;
                }
                System.out.println("Try again.\n");
            }

            System.out.print("Enter message: ");
            String msg = input.nextLine();

            Message m = new Message(recipient, msg);

            System.out.println(m.checkMessageLength());

            if (m.checkMessageLength().equals("Message ready to send.")) {
                m.createMessageHash();
                System.out.println("1. Send Message");
                System.out.println("2. Disregard Message");
                System.out.println("3. Store Message");
                int opt = input.nextInt();
                input.nextLine();
                System.out.println(m.sentMessage(opt));

                System.out.println("\n--- Message Details ---");
                System.out.println("Message ID: " + m.messageID);
                System.out.println("Message Hash: " + m.messageHash);
                System.out.println("Recipient: " + m.recipient);
                System.out.println("Message: " + m.message);
            } else {
                System.out.println("Message not sent due to length.");
            }
        }
        System.out.println("Total messages sent: " + sentMessages.size());
    }

    static void showMessages() {
        if (sentMessages.isEmpty()) {
            System.out.println("No messages sent yet.");
        } else {
            for (Message m : sentMessages) {
                System.out.println("\n--- Message ---");
                System.out.println("ID: " + m.messageID);
                System.out.println("Hash: " + m.messageHash);
                System.out.println("Recipient: " + m.recipient);
                System.out.println("Message: " + m.message);
            }
        }
    }
}

class Message {
    String messageID;
    String recipient;
    String message;
    String messageHash;

    public Message(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
        this.messageID = generateMessageID();
    }

    String generateMessageID() {
        Random rand = new Random();
        long id = 1000000L + rand.nextInt(900000);
        return String.valueOf(id);
    }

    String checkMessageLength() {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int over = message.length() - 250;
            return "Message exceeds 250 characters by " + over + "; please reduce the size.";
        }
    }

    String checkRecipientCell() {
        if (recipient.length() <= 12 && recipient.startsWith("+") && recipient.substring(1).matches("\\d+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    String createMessageHash() {
        String first2 = messageID.substring(0, 2);
        int msgNum = PROGPART2.sentMessages.size() + 1;
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        this.messageHash = first2 + ":" + msgNum + ":" + firstWord + lastWord;
        return messageHash;
    }

    String sentMessage(int option) {
        if (option == 1) {
            PROGPART2.sentMessages.add(this);
            return "Message successfully sent.";
        } else if (option == 2) {
            return "Message disregarded.";
        } else if (option == 3) {
            PROGPART2.sentMessages.add(this);
            return "Message successfully stored.";
        }
        return "Invalid option";
    }
}