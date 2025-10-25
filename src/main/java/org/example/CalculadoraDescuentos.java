package org.example;

public class CalculadoraDescuentos {

    public double calcularPrecioFinal(double precioOriginal, double porcentajeDescuento) {
        // Validar precio
        if (precioOriginal <= 0) {
            throw new IllegalArgumentException("El precio original debe ser mayor que cero");
        }

        // Validar rango del descuento
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }

        // Casos especiales
        if (porcentajeDescuento == 0) {
            return Math.round(precioOriginal * 100.0) / 100.0;
        }

        if (porcentajeDescuento == 100) {
            return 0.00;
        }

        // Calcular el precio con descuento
        double precioFinal = precioOriginal * (1 - porcentajeDescuento / 100);

        // Redondear a dos decimales
        return Math.round(precioFinal * 100.0) / 100.0;
    }
}

