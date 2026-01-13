package de.neuefische.java.nfjava011225springtodoapp;

import java.util.List;

public record RickMortyApiResponse(
        RickMortyApiInfo info,
        List<RickMortyApiCharacter> results
) {
}
