package org.example;

import java.util.Scanner;

public class FunctionEjercicio14 {
    public static void Ejercicio14(){
        Scanner escaner = new Scanner(System.in);

        System.out.print("Introduzca un número: ");
        long numero = escaner.nextLong();

        int suerte = 0;
        int malaSuerte = 0;

        long temp = numero;
        while (temp > 0) {
            long digito = temp % 10;

            if (digito == 3 || digito == 7 || digito == 8 || digito == 9) {
                suerte++;
            } else {
                malaSuerte++;
            }

            temp /= 10;
        }

        if (suerte > malaSuerte) {
            System.out.println("El " + numero + " es un número afortunado.");
        } else {
            System.out.println("El " + numero + " no es un número afortunado.");
        }
    }
}
