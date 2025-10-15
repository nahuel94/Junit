package org.example;

public class Calculadora {
    public int sumar(int a, int b){
        return a + b;
    }
    public int division(int a, int b){
        if(b == 0){
            throw new IllegalArgumentException("No se pude dividir por cero");
        }
        return a / b;
    }
}
