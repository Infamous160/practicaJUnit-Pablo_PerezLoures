package com.dam.practicajunit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CirculoTest {
    @Test
    public void testConstructorVacio() {
        Circulo c = new Circulo();
        assertEquals(0, c.getRadio());
    }
    @Test
    public void testConstructorParametro() {
        Circulo c = new Circulo(5);
        assertEquals(5, c.getRadio());
    }
    @Test
    public void testGetRadio() {
        Circulo c = new Circulo(10);
        assertEquals(10, c.getRadio());
    }
    @Test
    public void testSetRadio() {
        Circulo c = new Circulo();
        c.setRadio(7);
        assertEquals(7, c.getRadio());
    }
    @Test
    public void testCalcularArea() {
        Circulo c = new Circulo(1);
        assertEquals(Math.PI, c.calcularArea(), 0.001);
    }
    @Test
    public void testCalcularPerimetro() {
        Circulo c = new Circulo(1);
        assertEquals(2 * Math.PI, c.calcularPerimetro(), 0.001);
    }
    @Test
    public void testMayorCirculo() {
        Circulo c1 = new Circulo(2);
        Circulo c2 = new Circulo(5);
        assertEquals(c2, c1.mayorCirculo(c2));
    }
}