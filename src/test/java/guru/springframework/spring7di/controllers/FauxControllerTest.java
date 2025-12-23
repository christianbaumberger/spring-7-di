package guru.springframework.spring7di.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles({"PROD", "EN"})
@SpringBootTest
class FauxControllerTest {

    @Autowired
    FauxController controller;

    @Test
    void getMessage() {
        System.out.println(controller.getMessage());
    }
}