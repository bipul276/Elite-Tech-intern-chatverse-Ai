package com.chatverse.restclient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Task 2: REST API Client
 * This program demonstrates how to call a public REST API using Java's HttpClient,
 * parse the JSON response using Jackson, and display structured output.
 */
public class Main {
    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts/1";
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) {
        try {
            // Create HTTP GET request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .GET()
                    .build();

            // Send the request and get response
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // Check if request was successful
            if (response.statusCode() == 200) {
                System.out.println("API Call Successful!");
                System.out.println("Status Code: " + response.statusCode());
                System.out.println("Response Body:");
                System.out.println(response.body());
                System.out.println();

                // Parse JSON response
                JsonNode jsonNode = objectMapper.readTree(response.body());

                // Extract and display structured data
                System.out.println("Parsed JSON Data:");
                System.out.println("User ID: " + jsonNode.get("userId").asInt());
                System.out.println("Post ID: " + jsonNode.get("id").asInt());
                System.out.println("Title: " + jsonNode.get("title").asText());
                System.out.println("Body: " + jsonNode.get("body").asText());

            } else {
                System.out.println("API Call Failed with status code: " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}