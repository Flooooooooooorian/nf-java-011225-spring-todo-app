package de.neuefische.java.nfjava011225springtodoapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.test.autoconfigure.AutoConfigureMockRestServiceServer;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureMockRestServiceServer
class CharacterControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    MockRestServiceServer mockRestServiceServer;

    @Test
    void getAllCharacters() throws Exception {

        mockRestServiceServer.expect(requestTo("https://rickandmortyapi.com/api/character"))
                        .andRespond(withSuccess("""
                                      {
                                          "info": {
                                            "count": 2,
                                            "pages": 2
                                          },
                                          "results": [
                                              {
                                                "id": 1,
                                                "name": "Rick Sanchez",
                                                "status": "Alive",
                                                "species": "Human",
                                                "episode": [
                                                    "https://rickandmortyapi.com/api/episode/1",
                                                    "https://rickandmortyapi.com/api/episode/2",
                                                    "https://rickandmortyapi.com/api/episode/3"
                                                ]
                                            }
                                          ]
                                      }
                                """, MediaType.APPLICATION_JSON));

        mockMvc.perform(get("/api/characters"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [
                          {
                              "id": 1,
                              "name": "Rick Sanchez",
                              "status": "Alive",
                              "species": "Human",
                              "episode": [
                                  "https://rickandmortyapi.com/api/episode/1",
                                  "https://rickandmortyapi.com/api/episode/2",
                                  "https://rickandmortyapi.com/api/episode/3"
                              ]
                          }
                        ]
                        """));
    }
}
