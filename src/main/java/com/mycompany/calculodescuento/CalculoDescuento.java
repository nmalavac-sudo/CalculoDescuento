/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;

// Archivo: CalculoDescuento.java
// Autor: Melissa Alava
// Descripción: Programa que calcula el descuento aplicado a una compra,
// utilizando métodos con parámetros, retorno de valores y sobrecarga en Java.

public class CalculoDescuento {

    /**
     * Método que calcula el valor del descuento aplicado a un monto total
     * @param montoTotal Monto total de la compra
     * @param porcentajeDescuento Porcentaje de descuento a aplicar
     * @return El valor del descuento
     */
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    /**
     * Método sobrecargado que aplica un descuento por defecto del 10%
     * @param montoTotal Monto total de la compra
     * @return El valor del descuento
     */
    public static double calcularDescuento(double montoTotal) {
        double porcentajeDescuento = 10.0; // descuento por defecto
        return calcularDescuento(montoTotal, porcentajeDescuento);
    }

    public static void main(String[] args) {
        // Ejemplo 1: Usando el descuento por defecto (10%)
        double monto1 = 1000.0;
        double descuento1 = calcularDescuento(monto1);
        double totalPagar1 = monto1 - descuento1;

        System.out.println("Monto original: $" + monto1);
        System.out.println("Descuento aplicado (10%): $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalPagar1);
        System.out.println("--------------------------------------");

        // Ejemplo 2: Usando un porcentaje de descuento explícito (15%)
        double monto2 = 2000.0;
        double porcentaje2 = 15.0;
        double descuento2 = calcularDescuento(monto2, porcentaje2);
        double totalPagar2 = monto2 - descuento2;

        System.out.println("Monto original: $" + monto2);
        System.out.println("Descuento aplicado (" + porcentaje2 + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalPagar2);
    }
}

