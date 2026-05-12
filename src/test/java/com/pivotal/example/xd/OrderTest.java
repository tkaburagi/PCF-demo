package com.pivotal.example.xd;

import static org.junit.Assert.*;
import org.junit.Test;

public class OrderTest {

    @Test
    public void testGetSetState() {
        Order order = new Order();
        assertNull(order.getState());
        order.setState("ca");
        assertEquals("ca", order.getState());
    }

    @Test
    public void testGetSetAmount() {
        Order order = new Order();
        assertEquals(0, order.getAmount());
        order.setAmount(100);
        assertEquals(100, order.getAmount());
    }

    @Test
    public void testToBytesAndFromBytes() {
        Order original = new Order();
        original.setState("ny");
        original.setAmount(250);

        byte[] bytes = original.toBytes();
        assertNotNull(bytes);
        assertTrue(bytes.length > 0);

        Order deserialized = Order.fromBytes(bytes);
        assertNotNull(deserialized);
        assertEquals("ny", deserialized.getState());
        assertEquals(250, deserialized.getAmount());
    }

    @Test
    public void testFromBytesWithInvalidData() {
        Order result = Order.fromBytes(new byte[]{0, 1, 2, 3});
        assertNull(result);
    }

    @Test
    public void testSerializationRoundTripMultipleOrders() {
        String[] states = {"ca", "tx", "fl", "wa"};
        int[] amounts = {10, 20, 30, 40};

        for (int i = 0; i < states.length; i++) {
            Order order = new Order();
            order.setState(states[i]);
            order.setAmount(amounts[i]);

            Order restored = Order.fromBytes(order.toBytes());
            assertEquals(states[i], restored.getState());
            assertEquals(amounts[i], restored.getAmount());
        }
    }

    @Test
    public void testToBytesProducesDifferentBytesForDifferentOrders() {
        Order order1 = new Order();
        order1.setState("ca");
        order1.setAmount(10);

        Order order2 = new Order();
        order2.setState("ny");
        order2.setAmount(20);

        byte[] bytes1 = order1.toBytes();
        byte[] bytes2 = order2.toBytes();

        assertFalse(java.util.Arrays.equals(bytes1, bytes2));
    }
}
