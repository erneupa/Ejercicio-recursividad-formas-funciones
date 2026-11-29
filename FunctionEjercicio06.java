package org.example;

import java.util.Scanner;

public class FunctionEjercicio06 {
    public static void ERjercicio06(){
        Scanner escaner=new Scanner(System.in);

        System.out.println("Escribe un número con almenos 2 dígitos: ");
        int numeroUsuario= escaner.nextInt();

        int numeroCopia=numeroUsuario;

        int contador=0;

        while (numeroCopia>0){
            numeroCopia=numeroCopia/10;
            contador++;
        }

        numeroCopia=numeroUsuario;

        int numeroDivisor=0;

        while (numeroDivisor==0||numeroDivisor>contador){
            System.out.println("Escribe un número por donde quieres partir: ");
            numeroDivisor= escaner.nextInt();

        }

        int contador2=0;

        while (contador-numeroDivisor+1>contador2){
            numeroCopia=numeroCopia/10;
            contador2++;
        }

        System.out.println("Número 1: "+numeroCopia);

        contador2=0;
        numeroCopia=numeroUsuario;

        int numero=0;
        int potenciar=1;
        while (contador-numeroDivisor>=contador2){
            numero= numeroCopia%(10)*potenciar+numero;
            numeroCopia/=10;
            potenciar*=10;


            contador2++;
        }

        System.out.println("Número 2: "+numero);


    }
}
