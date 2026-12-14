package com.example.myapplication;

import org.junit.Test;

import static org.junit.Assert.*;
public class ExampleUnitTest {
    @Test
    public void addition_isCorrect() {
        assertEquals(4, 2 + 2);
    }
    public void zDziesietnegoNainnySystem_jezeliBinarny() {
        assertEquals("1010", Kalkulator.zDziesietnegoNainnySystem(10, 2));
    }

    @Test
    public void zDziesietnegoNainnySystem_jezeliSzesnastkowy(){
        assertEquals("A2",Kalkulator.zDziesietnegoNainnySystem(162, 16));
    }

    @Test
    public void zDziesietnegoNainnySystem_jezeliDziesietny(){
        assertEquals("20",Kalkulator.zDziesietnegoNainnySystem(20,10));
    }

    @Test
    public void naDziesietnyZinnegoSystemu_jezeliBinarny() {
        assertEquals(10,Kalkulator.naDziesietnyZinnegoSystemu("1010",2));
    }
    @Test
    public void naDziesietnyZinnegoSystemu_jezeliSzesnastkowy(){
        assertEquals(162,Kalkulator.naDziesietnyZinnegoSystemu("A2",16));
    }

    @Test
    public void naDziesietnyZinnegoSystemu_jezeliDziesietny(){
        assertEquals(20,Kalkulator.naDziesietnyZinnegoSystemu("20", 10));
    }
}