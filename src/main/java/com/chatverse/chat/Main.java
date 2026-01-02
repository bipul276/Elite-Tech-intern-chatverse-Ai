package com.chatverse.chat;

import java.util.Scanner;

/**
 * Task 3: Multithreaded Chat Application - Main
 * Choose to run as server or client.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Chat Application");
        System.out.println("1. Start Server");
        System.out.println("2. Start Client");
        System.out.print("Choose option (1 or 2): ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (choice == 1) {
            ChatServer.main(args);
        } else if (choice == 2) {
            ChatClient.main(args);
        } else {
            System.out.println("Invalid choice");
        }
    }
}