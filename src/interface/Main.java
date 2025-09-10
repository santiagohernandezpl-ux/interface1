

package org.example;

public class Main {
    public static void main(String[] args) {
        org.example.Figura f1 = new org.example.Cuadrado(4);
        org.example.Figura f2 = new org.example.Circulo(3);

        System.out.println("Área cuadrado: " + f1.calcularArea());
        System.out.println("Área círculo: " + f2.calcularArea());
    }
}