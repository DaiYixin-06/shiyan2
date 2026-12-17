package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * App 的单元测试，验证平均分与最高分计算。
 */
public class AppTest {

    private final int[] scores = {88, 92, 79, 95, 61};

    @Test
    public void testAverage() {
        assertEquals(83.0, App.average(scores), 0.01);
    }

    @Test
    public void testMax() {
        assertEquals(95, App.max(scores));
    }

    @Test
    public void testMin() {
        assertEquals(61, App.min(scores));
    }

    @Test
    public void testEmpty() {
        assertEquals(0.0, App.average(new int[0]), 0.01);
    }
}
