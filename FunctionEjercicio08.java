package org.example;

import java.util.Scanner;

public class FunctionEjercicio08 {
    public static void Ejercicio08() {
        Scanner escaner = new Scanner(System.in);

        System.out.print("Introduzca un número entero (mayor que cero): ");
        long numero = escaner.nextLong();

        long invertido = 0;
        int comidos = 0;


        long copia = numero;
        while (copia > 0) {
            long digito = copia % 10;
            if (digito == 0 || digito == 8) {
                comidos++;
            } else {
                invertido = invertido * 10 + digito;
            }
            copia /= 10;
        }


        long resultado = 0;
        while (invertido > 0) {
            resultado = resultado * 10 + (invertido % 10);
            invertido /= 10;
        }


        if (comidos == 0) {
            System.out.println("El gusano numérico no se ha comido ningún dígito.");
        } else {
            System.out.println("Número original: " + numero);
            System.out.println("Después de haber sido comido por el gusano numérico se queda en " + resultado);
        }

    }
}
