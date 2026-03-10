package com.chatverse;

public class Character {
    private String id;
    private String name;
    private String theme;
    private String icon;
    private String personality;
    private String vibe;

    public Character() {
    }

    public Character(String id, String name, String theme, String icon, String personality, String vibe) {
        this.id = id;
        this.name = name;
        this.theme = theme;
        this.icon = icon;
        this.personality = personality;
        this.vibe = vibe;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    public String getVibe() {
        return vibe;
    }

    public void setVibe(String vibe) {
        this.vibe = vibe;
    }
}
