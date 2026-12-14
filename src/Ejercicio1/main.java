package Ejercicio1;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce uno numero decimal: ");
        String linea = scanner.nextLine().trim();

        if (linea.isEmpty()) {
            System.out.println("No se introdujo ningun numero.");
            scanner.close();
            return;

        }

        String[] partes = linea.split("\\s+");
        Thread[] hilos = new Thread[partes.length];

        for (int i = 0; i < partes.length; i++) {
            try {
                int numero = Integer.parseInt(partes[i]);
                hilos[i] = new Thread(new Convertidor(numero), "Convertidor-" + (i + 1));
                hilos[i].start();
            } catch (NumberFormatException e) {
                System.err.println("Valor no valido: " + partes[i]);
            }
        }

        for (Thread hilo : hilos) {
            if (hilo == null) {
                continue;
            }
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Hilo principal interrumpido.");
            }
        }

        System.out.println("Conversiones finalizadas.");
        scanner.close();
    }
}
