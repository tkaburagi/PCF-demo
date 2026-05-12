package com.pivotal.example.xd;

import static org.junit.Assert.*;
import org.junit.Test;

import java.util.Iterator;

public class HeatMapTest {

    @Test
    public void testStatesArrayNotEmpty() {
        assertNotNull(HeatMap.states);
        assertTrue(HeatMap.states.length > 0);
    }

    @Test
    public void testStatesContainsKnownStates() {
        boolean foundCa = false;
        boolean foundNy = false;
        boolean foundTx = false;

        for (String state : HeatMap.states) {
            if ("ca".equals(state)) foundCa = true;
            if ("ny".equals(state)) foundNy = true;
            if ("tx".equals(state)) foundTx = true;
        }

        assertTrue(foundCa);
        assertTrue(foundNy);
        assertTrue(foundTx);
    }

    @Test
    public void testConstructorCreatesEmptyHeatMap() {
        HeatMap heatMap = new HeatMap();
        assertNotNull(heatMap.heatMap);
        assertTrue(heatMap.heatMap.isEmpty());
    }

    @Test
    public void testAddOrderSum() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 100);

        assertEquals(1, heatMap.heatMap.size());

        HeatMapItem item = heatMap.heatMap.iterator().next();
        assertEquals("ca", item.getState());
        assertEquals(100, item.getValue());
    }

    @Test
    public void testAddMultipleOrderSums() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 100);
        heatMap.addOrderSum("ny", 200);
        heatMap.addOrderSum("tx", 50);

        assertEquals(3, heatMap.heatMap.size());
    }

    @Test
    public void testAddOrderSumWithSameValueKeepsBoth() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 100);
        heatMap.addOrderSum("ny", 100);

        assertEquals(2, heatMap.heatMap.size());
    }

    @Test
    public void testAssignColors() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 10);
        heatMap.addOrderSum("ny", 20);
        heatMap.addOrderSum("tx", 30);

        heatMap.assignColors();

        Iterator<HeatMapItem> it = heatMap.heatMap.iterator();
        while (it.hasNext()) {
            HeatMapItem item = it.next();
            assertNotNull(item.getHeatMapColor());
            assertTrue(item.getHeatMapColor().startsWith("#"));
        }
    }

    @Test
    public void testAssignColorsWithSingleItem() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 10);

        heatMap.assignColors();

        HeatMapItem item = heatMap.heatMap.iterator().next();
        assertNotNull(item.getHeatMapColor());
        assertTrue(item.getHeatMapColor().startsWith("#"));
    }

    @Test
    public void testHeatMapItemsSortedByValue() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("tx", 300);
        heatMap.addOrderSum("ca", 100);
        heatMap.addOrderSum("ny", 200);

        Iterator<HeatMapItem> it = heatMap.heatMap.iterator();
        int previousValue = Integer.MIN_VALUE;
        while (it.hasNext()) {
            HeatMapItem item = it.next();
            assertTrue(item.getValue() >= previousValue);
            previousValue = item.getValue();
        }
    }

    @Test
    public void testAssignColorsGradient() {
        HeatMap heatMap = new HeatMap();
        heatMap.addOrderSum("ca", 0);
        heatMap.addOrderSum("ny", 50);
        heatMap.addOrderSum("tx", 100);

        heatMap.assignColors();

        Iterator<HeatMapItem> it = heatMap.heatMap.iterator();
        String firstColor = it.next().getHeatMapColor();
        String lastColor = null;
        while (it.hasNext()) {
            lastColor = it.next().getHeatMapColor();
        }

        assertNotNull(firstColor);
        assertNotNull(lastColor);
        assertFalse("First and last colors should differ", firstColor.equals(lastColor));
    }
}
