package com.chatverse.chat;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

/**
 * Task 3: Multithreaded Chat Application - Server
 * This server accepts multiple clients and broadcasts messages to all connected clients.
 */
public class ChatServer {
    private static final int PORT = 12345;
    private static Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        System.out.println("Chat Server starting on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server is running. Waiting for clients...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected: " + socket.getInetAddress());

                ClientHandler clientHandler = new ClientHandler(socket);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    // Broadcast message to all clients
    public static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(message);
            }
        }
    }

    // Remove client when they disconnect
    public static void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("Client disconnected");
    }

    // Handler for each client connection
    static class ClientHandler implements Runnable {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;
        private String username;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                // Get username
                out.println("Enter your username:");
                username = in.readLine();
                System.out.println(username + " joined the chat");
                broadcast(username + " joined the chat", this);

                String message;
                while ((message = in.readLine()) != null) {
                    String fullMessage = username + ": " + message;
                    System.out.println(fullMessage);
                    broadcast(fullMessage, this);
                }

            } catch (IOException e) {
                System.out.println("Client error: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    // ignore
                }
                removeClient(this);
                broadcast(username + " left the chat", this);
            }
        }

        public void sendMessage(String message) {
            out.println(message);
        }
    }
}