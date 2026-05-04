package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class apptest {

    @Test
    public void testapp() {

        App app = new App();

        assertEquals("Hello from Maven CI Pipeline!", app.getMessage());
    }
}