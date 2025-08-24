package com.dl;

import java.io.InputStream;
import java.util.Random;
import java.util.Scanner;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==============================");
            System.out.println(" PRACTICA JAVA - com.dl");
            System.out.println("==============================");
            System.out.println("1) Ejercicio 1 – Arrays");
            System.out.println("2) Ejercicio 2 – Matrices");
            System.out.println("3) Ejercicio 3 – Factorial (Recursivo)");
            System.out.println("4) Ejercicio 4 – Fibonacci (Recursivo)");
            System.out.println("5) Ejercicio 5 – JSON n niveles (Recursivo)");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");

            String op = SC.nextLine().trim();
            switch (op) {
                case "1" -> ejercicio1();
                case "2" -> ejercicio2();
                case "3" -> ejercicio3();
                case "4" -> ejercicio4();
                case "5" -> ejercicio5();
                case "0" -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    // ---------- Ejercicio 1 – Arrays ----------
    public static void ejercicio1() {
        int[] numeros = new int[10];
        int suma = 0;
        System.out.println("\nEjercicio 1 – Arrays");
        for (int i = 0; i < numeros.length; i++) {
            while (true) {
                System.out.print("Ingrese número [" + (i + 1) + "]: ");
                String entrada = SC.nextLine().trim();
                try {
                    numeros[i] = Integer.parseInt(entrada);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Intente de nuevo.");
                }
            }
            suma += numeros[i];
        }
        int mayor = numeros[0];
        int menor = numeros[0];
        for (int n : numeros) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }
        double promedio = (double) suma / numeros.length;
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        System.out.println("Promedio: " + promedio);
    }

    // ---------- Ejercicio 2 – Matrices ----------
    public static void ejercicio2() {
        Random rand = new Random();
        int[][] matriz = new int[3][3];

        System.out.println("\nEjercicio 2 – Matrices");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = rand.nextInt(9) + 1; // 1..9
            }
        }
        System.out.println("Matriz generada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + (j < 2 ? " " : ""));
            }
            System.out.println();
        }
        for (int i = 0; i < 3; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 3; j++) sumaFila += matriz[i][j];
            System.out.println("Suma fila " + (i + 1) + ": " + sumaFila);
        }
        for (int j = 0; j < 3; j++) {
            int sumaCol = 0;
            for (int i = 0; i < 3; i++) sumaCol += matriz[i][j];
            System.out.println("Suma columna " + (j + 1) + ": " + sumaCol);
        }
    }

    // ---------- Ejercicio 3 – Recursividad (Factorial) ----------
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n <= 1) return 1L;
        return n * factorial(n - 1);
    }

    public static void ejercicio3() {
        System.out.println("\nEjercicio 3 – Factorial (recursivo)");
        int n = leerEnteroNoNegativo("Ingrese un número entero >= 0: ");
        System.out.println("Factorial de " + n + " = " + factorial(n));
    }

    // ---------- Ejercicio 4 – Recursividad (Fibonacci) ----------
    public static long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser >= 0");
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void ejercicio4() {
        System.out.println("\nEjercicio 4 – Fibonacci (recursivo)");
        int n = leerEnteroNoNegativo("¿Cuántos términos desea mostrar? n >= 1: ");
        if (n == 0) {
            System.out.println("Nada que mostrar.");
            return;
        }
        System.out.print("Serie Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + (i < n - 1 ? " " : ""));
        }
        System.out.println();
    }

    // ---------- Ejercicio 5 – Recursividad aplicada a JSON ----------
    public static void ejercicio5() {
        System.out.println("\nEjercicio 5 – Recorrer JSON con recursividad");
        try (InputStream in = App.class.getResourceAsStream("/data.json")) {
            if (in == null) {
                System.out.println("No se encontró data.json en resources.");
                return;
            }
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(in);
            recorrerJSON(root, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void recorrerJSON(JsonNode node, String indent) {
        if (node.isObject()) {
            node.fieldNames().forEachRemaining(field -> {
                System.out.println(indent + field + ":");
                recorrerJSON(node.get(field), indent + "  ");
            });
        } else if (node.isArray()) {
            int idx = 0;
            for (JsonNode item : node) {
                System.out.println(indent + "[" + idx + "]");
                recorrerJSON(item, indent + "  ");
                idx++;
            }
        } else {
            System.out.println(indent + node.asText());
        }
    }

    private static int leerEnteroNoNegativo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= 0) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Entrada inválida. Intente de nuevo.");
        }
    }
}
