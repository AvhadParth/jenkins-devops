package com.mycompany.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testCalculate() {
        assertEquals(50, App.calculate(5));
    }

    @Test
    void testNullPointerBug() {
        assertThrows(NullPointerException.class, () -> {
            App.printLength(null);
        });
    }
}
