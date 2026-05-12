package com.pivotal.example.xd.controller;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import com.pivotal.example.xd.HeatMap;
import com.pivotal.example.xd.Order;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class OrderControllerTest {

    private Map<String, Queue<Order>> stateOrdersMap;

    @Before
    public void setUp() throws Exception {
        stateOrdersMap = new HashMap<String, Queue<Order>>();
        for (int i = 0; i < HeatMap.states.length; i++) {
            stateOrdersMap.put(HeatMap.states[i], new ArrayBlockingQueue<Order>(10));
        }

        Field field = OrderController.class.getDeclaredField("stateOrdersMap");
        field.setAccessible(true);
        field.set(null, stateOrdersMap);
    }

    @Test
    public void testRegisterOrder() {
        Order order = new Order();
        order.setState("ca");
        order.setAmount(100);

        OrderController.registerOrder(order);

        Queue<Order> queue = stateOrdersMap.get("ca");
        assertEquals(1, queue.size());
        assertEquals(100, queue.peek().getAmount());
    }

    @Test
    public void testRegisterMultipleOrders() {
        for (int i = 0; i < 5; i++) {
            Order order = new Order();
            order.setState("ny");
            order.setAmount((i + 1) * 10);
            OrderController.registerOrder(order);
        }

        Queue<Order> queue = stateOrdersMap.get("ny");
        assertEquals(5, queue.size());
    }

    @Test
    public void testRegisterOrderQueueFull() {
        for (int i = 0; i < 12; i++) {
            Order order = new Order();
            order.setState("tx");
            order.setAmount((i + 1) * 10);
            OrderController.registerOrder(order);
        }

        Queue<Order> queue = stateOrdersMap.get("tx");
        assertEquals(10, queue.size());
        assertEquals(30, queue.peek().getAmount());
    }

    @Test
    public void testRegisterOrderDifferentStates() {
        Order order1 = new Order();
        order1.setState("ca");
        order1.setAmount(100);
        OrderController.registerOrder(order1);

        Order order2 = new Order();
        order2.setState("ny");
        order2.setAmount(200);
        OrderController.registerOrder(order2);

        assertEquals(1, stateOrdersMap.get("ca").size());
        assertEquals(1, stateOrdersMap.get("ny").size());
    }

    @Test
    public void testGetOrderSumViaReflection() throws Exception {
        Order order1 = new Order();
        order1.setState("fl");
        order1.setAmount(50);
        OrderController.registerOrder(order1);

        Order order2 = new Order();
        order2.setState("fl");
        order2.setAmount(75);
        OrderController.registerOrder(order2);

        int sum = 0;
        Queue<Order> q = stateOrdersMap.get("fl");
        for (Order o : q) {
            sum += o.getAmount();
        }
        assertEquals(125, sum);
    }
}
