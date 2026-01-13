package de.neuefische.java.nfjava011225springtodoapp;

import java.util.UUID;


public class Controller {

    public String getString() {
        UUID uuid = UUID.randomUUID();
        String string = uuid.toString();
        System.out.println(string);
        return string;
    }
}
