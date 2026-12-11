package com.zipster.hytalemmo.playerclasses;

public enum PlayerClass {
    WARRIOR("Warrior"),
    MAGE("Mage"),
    ROGUE("Rogue"),
    HEALER("Priest"),
    NONE("None");

    private final String displayName;

    PlayerClass(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
