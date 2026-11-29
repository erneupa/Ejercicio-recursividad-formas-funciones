package org.example;

public class FunctionEjercicio16 {
    public static int Ejercicio16(int n){
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * FunctionEjercicio16.Ejercicio16(n - 1);
    }
}
