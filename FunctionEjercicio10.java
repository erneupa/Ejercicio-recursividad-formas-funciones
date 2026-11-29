package org.example;

import java.util.Scanner;

public class FunctionEjercicio10 {
    public static void Ejercicio10() {
        Scanner escaner = new Scanner(System.in);

        System.out.print("Introduzca un número: ");
        long numero = escaner.nextLong();

        long resultado;

        if (numero < 10) {
            resultado = numero;
        } else {
            long ultimo = numero % 10;
            long resto = numero / 10;

            long potencia = 1;
            long aux = resto;
            while (aux > 0) {
                potencia *= 10;
                aux /= 10;
            }

            resultado = ultimo * potencia + resto;
        }

        System.out.println("El número resultado es " + resultado);



    }
}
