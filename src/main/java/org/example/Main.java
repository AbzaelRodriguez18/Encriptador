package org.example;

import java.util.Scanner;

public class Main {
    private static final String LETRAS = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ0123456789";

    // Debe tener EXACTAMENTE la misma longitud (37) Ambos arrays
    private static final String SIMBOLOS = "!@#$%&/()=?¿¡*+[]{}<>-|;:.,_~¬^°§€£¢¥";


    public static String cifrar(String mensaje, int desplazamiento) {
        StringBuilder resultado = new StringBuilder();
        mensaje = mensaje.toUpperCase(); // Trabajamos en mayúsculas para simplificar la búsqueda

        for (int i = 0; i < mensaje.length(); i++) {
            char caracter = mensaje.charAt(i);

            // Buscamos la posición numérica de la letra en nuestro alfabeto normal
            int indiceOriginal = LETRAS.indexOf(caracter);

            if (indiceOriginal != -1) {
                // FÓRMULA (Posición + Clave) % LongitudTotal
                // Esto permite que el cifrado sea circular (si llegamos al final, volvemos al principio)
                int indiceCifrado = (indiceOriginal + desplazamiento) % SIMBOLOS.length();

                // Sustituimos la letra por el SÍMBOLO que está en la nueva posición calculada
                resultado.append(SIMBOLOS.charAt(indiceCifrado));
            } else {
                // Si el carácter no está en la lista (espacio), lo dejamos igual
                resultado.append(caracter);
            }
        }
        // Invertimos el texto final para dificultar la lectura visual
        return resultado.reverse().toString();
    }

    public static String descifrar(String mensajeCifrado, int desplazamiento) {
        // Revertimos la inversión
        String mensajeInvertido = new StringBuilder(mensajeCifrado).reverse().toString();
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < mensajeInvertido.length(); i++) {
            char caracter = mensajeInvertido.charAt(i);

            // Buscamos el carácter en la lista de SÍMBOLOS
            int indiceEnSimbolos = SIMBOLOS.indexOf(caracter);

            if (indiceEnSimbolos != -1) {
                //  Restamos el desplazamiento
                int indiceOriginal = (indiceEnSimbolos - desplazamiento) % LETRAS.length();

                // a veces el módulo de un negativo puede dar negativo.
                // Si el resultado es menor que 0, sumamos la longitud para dar la vuelta correctamente.
                if (indiceOriginal < 0) {
                    indiceOriginal += LETRAS.length();
                }

                // Recuperamos la letra original del alfabeto normal
                resultado.append(LETRAS.charAt(indiceOriginal));
            } else {
                resultado.append(caracter);
            }
        }
        // Devolvemos el mensaje legible en minúsculas
        return resultado.toString().toLowerCase();
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Que mensaje quieres Enviar?");
        String mensaje = teclado.nextLine();

        System.out.println("Dime un numero (Clave de cifrado)");
        int clave = teclado.nextInt();

        System.out.println(" Cifrado Híbrido (César + Símbolos + Inversión)");


        String encriptado = cifrar(mensaje, clave);
        System.out.println("Original: " + mensaje);
        System.out.println("Clave:    " + clave);
        System.out.println("Cifrado:  " + encriptado);


        String desencriptado = descifrar(encriptado, clave);
        System.out.println("Descifrado Correcto: " + desencriptado);


        String intentoFallido = descifrar(encriptado, clave + 5);
        System.out.println("Descifrado Incorrecto (Clave + 5): " + intentoFallido );
    }
}