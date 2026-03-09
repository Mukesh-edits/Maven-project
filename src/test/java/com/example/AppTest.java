package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

import java.beans.Transient;

public class AppTest{

    @Test
    public void testAdition(){
        assertEquals(8,App.add(5,3));
    }
}