package com.chatverse.recommendation;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.chatverse.Character;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Task 4: AI-Based Recommendation System
 * This program recommends characters based on user preferences (vibe).
 * Uses simple logic with Java collections and streams.
 */
public class Main {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static List<Character> characters;

    public static void main(String[] args) {
        loadCharacters();

        if (characters == null || characters.isEmpty()) {
            System.out.println("No characters loaded. Exiting.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to ChatVerse AI Recommendation System!");
        System.out.println("Available vibes: " + getAvailableVibes());
        System.out.print("Enter your preferred vibe: ");

        String preferredVibe = scanner.nextLine().trim();

        List<Character> recommendations = recommendCharacters(preferredVibe);

        System.out.println("\nRecommended characters for vibe '" + preferredVibe + "':");
        if (recommendations.isEmpty()) {
            System.out.println("No characters found for this vibe.");
        } else {
            for (Character c : recommendations) {
                System.out.println("- " + c.getName() + " (" + c.getVibe() + "): " + c.getPersonality());
            }
        }

        scanner.close();
    }

    private static void loadCharacters() {
        try (InputStream is = Main.class.getClassLoader().getResourceAsStream("data/characters.json")) {
            if (is != null) {
                characters = mapper.readValue(is, new TypeReference<List<Character>>() {});
                System.out.println("Loaded " + characters.size() + " characters.");
            } else {
                System.out.println("Characters file not found.");
            }
        } catch (IOException e) {
            System.err.println("Error loading characters: " + e.getMessage());
        }
    }

    private static List<String> getAvailableVibes() {
        return characters.stream()
                .map(Character::getVibe)
                .distinct()
                .collect(Collectors.toList());
    }

    private static List<Character> recommendCharacters(String vibe) {
        return characters.stream()
                .filter(c -> vibe.equalsIgnoreCase(c.getVibe()))
                .collect(Collectors.toList());
    }
}