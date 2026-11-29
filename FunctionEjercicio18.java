package org.example;

public class FunctionEjercicio18 {
    public static boolean Ejercicio18(String texto){
        if (texto.length() <= 1) {
            return true;
        }
        if (texto.charAt(0) != texto.charAt(texto.length() - 1)) {
            return false;
        }


        return Ejercicio18(texto.substring(1, texto.length() - 1));
    }
}
