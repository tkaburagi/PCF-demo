package com.pivotal.example.xd;

import static org.junit.Assert.*;
import org.junit.Test;

public class HeatMapItemTest {

    @Test
    public void testGetSetState() {
        HeatMapItem item = new HeatMapItem();
        assertNull(item.getState());
        item.setState("ca");
        assertEquals("ca", item.getState());
    }

    @Test
    public void testGetSetValue() {
        HeatMapItem item = new HeatMapItem();
        assertEquals(0, item.getValue());
        item.setValue(42);
        assertEquals(42, item.getValue());
    }

    @Test
    public void testGetSetHeatMapColor() {
        HeatMapItem item = new HeatMapItem();
        assertNull(item.getHeatMapColor());
        item.setHeatMapColor("#ff0000");
        assertEquals("#ff0000", item.getHeatMapColor());
    }

    @Test
    public void testCompareToLessThan() {
        HeatMapItem item1 = new HeatMapItem();
        item1.setValue(10);

        HeatMapItem item2 = new HeatMapItem();
        item2.setValue(20);

        assertTrue(item1.compareTo(item2) < 0);
    }

    @Test
    public void testCompareToGreaterThan() {
        HeatMapItem item1 = new HeatMapItem();
        item1.setValue(30);

        HeatMapItem item2 = new HeatMapItem();
        item2.setValue(10);

        assertTrue(item1.compareTo(item2) > 0);
    }

    @Test
    public void testCompareToEqualValuesReturnsPositive() {
        HeatMapItem item1 = new HeatMapItem();
        item1.setValue(10);

        HeatMapItem item2 = new HeatMapItem();
        item2.setValue(10);

        assertEquals(1, item1.compareTo(item2));
    }

    @Test(expected = RuntimeException.class)
    public void testCompareToNonHeatMapItem() {
        HeatMapItem item = new HeatMapItem();
        item.setValue(10);
        item.compareTo("not a HeatMapItem");
    }
}
