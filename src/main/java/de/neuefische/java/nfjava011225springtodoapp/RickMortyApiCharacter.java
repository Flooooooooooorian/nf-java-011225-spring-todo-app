package de.neuefische.java.nfjava011225springtodoapp;

import java.util.List;

public record RickMortyApiCharacter(
        int id,
        String name,
        String status,
        String species,
        List<String> episode) {
}
