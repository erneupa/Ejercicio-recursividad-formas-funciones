package org.example;

import java.util.Scanner;

public class functionEjercicio07 {
    public static void Ejercicio07() {

        boolean compuesto = true;
        int numero = 0;

        Scanner escaner = new Scanner(System.in);

        int contador=0;

        int mayor=0;
        int menor=mayor;
        float media=0;
        while (compuesto) {
            System.out.println("Escribe un número: ");
            numero = escaner.nextInt();

            if (numero < 2) {
                compuesto = false;
            } else {
                compuesto = false;
                for (int i = 2; i < numero; i++) {
                    if (numero % i == 0) {
                        compuesto = true;
                        break;
                    }
                }
            }

            int auxiliar=numero;

            if (compuesto) {
                if (contador == 0 || auxiliar > mayor) {
                    mayor = auxiliar;
                }
                if (contador == 0 || auxiliar < menor) {
                    menor = auxiliar;
                }

                media=media+numero;
            }



            contador++;
        }

        media=media/(contador-1);

        System.out.println("Ha introducido " + (contador -1) +" números no primos.");
        System.out.println("Máximo: " + mayor);
        System.out.println("Mínimo: " + menor);
        System.out.println("Media: " + media);
    }
}
