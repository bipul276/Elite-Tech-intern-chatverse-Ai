package com.chatverse;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

public class ChatService {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static List<Character> characters = new ArrayList<>();
    private static final Map<String, Character> charMap = new HashMap<>();
    private static Path chatsFile = Path.of(System.getProperty("java.io.tmpdir"), "chatverse_chats.txt");

    public static void init() {
        try {
            ClassPathResource resource = new ClassPathResource("data/characters.json");
            if (!resource.exists()) {
                characters = new ArrayList<>();
                return;
            }
            String json = new String(resource.getInputStream().readAllBytes());
            characters = mapper.readValue(json, new TypeReference<List<Character>>() {
            });
            for (Character c : characters) {
                charMap.put(c.getId(), c);
            }
        } catch (IOException e) {
            e.printStackTrace();
            characters = new ArrayList<>();
        }
    }

    public static List<Character> getCharacters() {
        if (characters.isEmpty())
            init();
        return characters;
    }

    public static List<Character> getCharactersByVibe(String vibe) {
        if (characters.isEmpty())
            init();
        return characters.stream()
                .filter(c -> vibe.equalsIgnoreCase(c.getVibe()))
                .collect(java.util.stream.Collectors.toList());
    }

    public static List<String> getVibes() {
        if (characters.isEmpty())
            init();
        return characters.stream()
                .map(Character::getVibe)
                .distinct()
                .collect(Collectors.toList());
    }

    public static String handleChat(String characterId, String message) {
        if (message == null)
            message = "";
        Character c = characterId != null ? charMap.get(characterId) : null;
        String name = c != null ? c.getName() : "AI";
        String personality = c != null ? c.getPersonality() : "";

        // Simple AI-like response generation
        String reply = generateReply(message, name, personality);

        // append to chats file
        try {
            String ts = ZonedDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            String line = String.format("[%s] %s -> %s\n", ts, name, message);
            Files.writeString(chatsFile, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception ex) {
            // ignore logging errors
        }
        return reply;
    }

    private static String generateReply(String message, String name, String personality) {
        String lowerMessage = message.toLowerCase();

        if (lowerMessage.contains("hello") || lowerMessage.contains("hi")) {
            return name + ": Hello! How are you feeling today?";
        } else if (lowerMessage.contains("how are you")) {
            return name + ": I'm doing well, thank you for asking. " + personality;
        } else if (lowerMessage.contains("weather")) {
            return name + ": I love talking about the weather! What's it like where you are?";
        } else if (lowerMessage.contains("bye") || lowerMessage.contains("goodbye")) {
            return name + ": Goodbye! It was nice chatting with you.";
        } else if (lowerMessage.contains("thank")) {
            return name + ": You're welcome! Happy to help.";
        } else {
            // Default response with personality
            return String.format("%s: (%s) I heard \"%s\"", name, personality, message);
        }
    }
}
