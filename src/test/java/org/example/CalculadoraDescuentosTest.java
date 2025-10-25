package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculadoraDescuentosTest {

    @Test
    public void deberiaCalcularDescuentoCorrectamente() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        double resultado = calc.calcularPrecioFinal(100, 20);
        assertEquals(80.00, resultado, 0.01);
    }

    @Test
    public void deberiaRetornarPrecioOriginalCuandoDescuentoEsCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        double resultado = calc.calcularPrecioFinal(150, 0);
        assertEquals(150.00, resultado, 0.01);
    }

    @Test
    public void deberiaRetornarCeroCuandoDescuentoEsCien() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        double resultado = calc.calcularPrecioFinal(80, 100);
        assertEquals(0.00, resultado, 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deberiaLanzarExcepcionCuandoPrecioEsCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        calc.calcularPrecioFinal(0, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deberiaLanzarExcepcionCuandoPrecioEsNegativo() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        calc.calcularPrecioFinal(-50, 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deberiaLanzarExcepcionCuandoDescuentoMenorQueCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        calc.calcularPrecioFinal(100, -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deberiaLanzarExcepcionCuandoDescuentoMayorQueCien() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        calc.calcularPrecioFinal(100, 120);
    }
}
