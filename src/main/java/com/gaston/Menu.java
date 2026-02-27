package com.gaston;

import java.util.Scanner;

public class Menu {

    public void mostrar() {

        try {
            ClienteApi cliente = new ClienteApi();
            String json = cliente.obtenerDatos();

            Conversor conversor = new Conversor(json);

            Scanner scanner = new Scanner(System.in);
            int opcion = 0;

            while (opcion != 7) {

                System.out.println("1) USD a ARS");
                System.out.println("2) ARS a USD");
                System.out.println("3) USD a BRL");
                System.out.println("4) BRL a USD");
                System.out.println("5) USD a COP");
                System.out.println("6) USD a CLP");
                System.out.println("7) Salir");

                opcion = scanner.nextInt();

                if (opcion == 7) {
                    System.out.println();
                    System.out.println("======================================");
                    System.out.println("Muchas gracias por usar nuestro 💱");
                    System.out.println("Conversor de Monedas");
                    System.out.println("¡Hasta la próxima!");
                    System.out.println("======================================");
                    break;
                }

                System.out.println("Ingrese cantidad:");
                double valor = scanner.nextDouble();

                double resultado = 0;

                switch (opcion) {
                    case 1 -> resultado = conversor.convertir("USD", "ARS", valor);
                    case 2 -> resultado = conversor.convertir("ARS", "USD", valor);
                    case 3 -> resultado = conversor.convertir("USD", "BRL", valor);
                    case 4 -> resultado = conversor.convertir("BRL", "USD", valor);
                    case 5 -> resultado = conversor.convertir("USD", "COP", valor);
                    case 6 -> resultado = conversor.convertir("USD", "CLP", valor);
                }

                System.out.println("Resultado: " + resultado);
            }

        } catch (Exception e) {
            System.out.println("Error en la conexión");
        }
    }
}