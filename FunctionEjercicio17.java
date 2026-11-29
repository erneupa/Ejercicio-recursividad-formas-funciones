package org.example;

public class FunctionEjercicio17 {
    public static int Ejercicio17(int n){
        if (n == 1) {
            return 1;
        }

        return n + Ejercicio17(n - 1);
    }
}
