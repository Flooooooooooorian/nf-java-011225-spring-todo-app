package de.neuefische.java.nfjava011225springtodoapp;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RickMortyApiService {

    private final RestClient restClient;

    public RickMortyApiService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://rickandmortyapi.com")
                .build();
    }

    public RickMortyApiResponse loadAllCharacters() {

        RickMortyApiResponse body = restClient.get()
                .uri("https://rickandmortyapi.com/api/character")
                .retrieve()
                .body(RickMortyApiResponse.class);

        return body;
    }

    public RickMortyApiResponse loadAllCharactersByStatus(String status) {
        return restClient.get()
                .uri("/api/character?status=" + status)
                .retrieve()
                .body(RickMortyApiResponse.class);
    }

    public RickMortyApiCharacter loadCharacterById(String id) {
        return restClient.get()
                .uri("/api/character/" + id)
                .retrieve()
                .body(RickMortyApiCharacter.class);
    }

    public int loadSpeciesCount(String species) {
        return restClient.get()
                .uri("/api/character?species=" + species)
                .retrieve()
                .body(RickMortyApiResponse.class)
                .info()
                .count();
    }
}
