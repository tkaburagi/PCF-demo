package com.pivotal.example.xd;

import static org.junit.Assert.*;
import org.junit.Test;

public class OrderGeneratorTest {

    @Test
    public void testStartAndStopGen() {
        OrderGenerator generator = new OrderGenerator();
        generator.startGen();
        generator.stopGen();
    }

    @Test
    public void testShutdown() {
        OrderGenerator generator = new OrderGenerator();
        generator.shutdown();
    }
}
