package de.neuefische.java.nfjava011225springtodoapp;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ControllerTest {
    Controller controller = new Controller();

    @Test
    void getString() {

        UUID exampleUUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
        System.out.println(exampleUUID);

        try (MockedStatic<UUID> uuid = Mockito.mockStatic(UUID.class)) {
            uuid.when(UUID::randomUUID).thenReturn(exampleUUID);

            assertEquals(controller.getString(), exampleUUID.toString());
        }
    }

    @Test
    void testUUID() {
        // 1. Create your "real" target UUID first
        UUID fixedUUID = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        System.out.println(fixedUUID);

        try (MockedStatic<UUID> mockedUuid = Mockito.mockStatic(UUID.class, invocation -> {
            if (invocation.getMethod().getName().equals("randomUUID")) {
                return fixedUUID;
            }
            return invocation.callRealMethod();
        })) {
            mockedUuid.when(UUID::randomUUID).thenReturn(fixedUUID);

            String result = controller.getString();

            System.out.println("Expected: " + fixedUUID.toString());
            System.out.println("Actual:   " + result);

            assertEquals(fixedUUID.toString(), result);
        }
    }
}
