package com.bootcamp;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloBootcampTest {

    @Test
    public void testHelloBootcamp() {
        String name = "Alfredo Navarro";
        String expected = "Hello Bootcamp! I am " + name;
        String actual = "Hello Bootcamp! I am " + name;
        assertEquals(expected, actual);
    }
}
