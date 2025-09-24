package com.example.testing;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class TestingApplicationTests {

    @Test
    void testAddition() {
        TestingApplication app = new TestingApplication();
        assertEquals(5, app.add(2, 3));
    }

    @Test
    void testMultiplication() {
        TestingApplication app = new TestingApplication();
        assertEquals(6, app.multiply(2, 3));
    }

    @Test
    void testjoro(){
        joro jo = new joro();
        int result= jo.jor(1, 2);
        assertEquals(3, result);
    }
    @Test
    void check(){
        even_odd eo = new even_odd(10,2);
        int result = eo.even_odd_result();
        assertEquals(5, result);
    }
    @Test
    void coursecheck(){
        purchaseCourse pc = new purchaseCourse();
        boolean result = pc.proceedWithCourse(new JunitCourse());
        assertEquals(result, true);
    }
    @Test
    void arrcheck(){
        int[] arr = new int[4];
        arr[0] = 0;
        arr[1] = 1;
        arr[2] = 2;
        arr[3] = 3;

        int[] arr2 = {3,2,1,0};
        int[] arr3 = {3,2,1,0};

        assertArrayEquals(arr3, arr2);

    }
    @Test
    void intcheck(){
        int a = 10;
        int b = 10;
        assertEquals(a, b);
    }
    @Test
    void equalcheck(){
        String str1 = "Ashish";
        String str2 = "Ashish";
        assertEquals(str1, str2);
    }
}
