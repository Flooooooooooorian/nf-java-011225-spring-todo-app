package de.neuefische.java.nfjava011225springtodoapp;

public record RickMortyApiInfo(
        int count,
        int pages,
        String next,
        String prev
) {
}
