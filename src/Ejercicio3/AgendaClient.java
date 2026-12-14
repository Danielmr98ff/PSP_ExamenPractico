package Ejercicio3;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class AgendaClient {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5150;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {

            System.out.println("Comandos: ADD <Nombre> <Telefono> | SEARCH <Nombre> | LIST | EXIT");

            while (true) {
                String comando = teclado.nextLine().trim();
                if (comando.isEmpty()) continue;

                out.println(comando);
                String respuesta = in.readLine();
                if (respuesta == null) break;
                System.out.println("Servidor -> " + respuesta);

                if (comando.equalsIgnoreCase("EXIT")) break;
            }
        } catch (IOException e) {
            System.err.println("No se pudo conectar con el servidor: " + e.getMessage());
        }

    }
}