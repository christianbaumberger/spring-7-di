package guru.springframework.spring7di.controllers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyControllerTest {

    @Test
    void sayHello() {
        MyController controller = new MyController();
        String greeting = controller.sayHello();
        assertEquals("Hello Everyone from Base Service", greeting);
    }
}