package Ejercicio3;

import java.io.*;
import java.net.*;
import java.util.*;

public class AgendaServer {
    private static final int PUERTO = 5150;

    private static final Map<String, String> agenda =
            Collections.synchronizedMap(new LinkedHashMap<>());

    public static void main(String[] args) {
        agenda.put("Ana", "600111222");
        agenda.put("Luis", "600333444");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("AgendaServer TCP escuchando en puerto " + PUERTO);

            while (true) {
                Socket cliente = servidor.accept();
                new Thread(() -> atenderCliente(cliente)).start();
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }

    }

    private static void atenderCliente(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String linea;
            while ((linea = in.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+");
                String comando = partes[0].toUpperCase();

                switch (comando) {
                    case "ADD":
                        if (partes.length < 3) {
                            out.println("FORMATO INCORRECTO");
                        } else {
                            agenda.put(partes[1], partes[2]);
                            out.println("OK ; GUARDADO");
                        }
                        break;

                    case "SEARCH":
                        if (partes.length < 2) {
                            out.println("FORMATO INCORRECTO");
                        } else {
                            String telefono = agenda.get(partes[1]);
                            out.println(telefono != null
                                    ? "TELEFONO: " + telefono
                                    : "NO ENCONTRADO");
                        }
                        break;

                    case "LIST":
                        out.println(listarContactos());
                        break;

                    case "EXIT":
                        out.println("ADIOS");
                        return;

                    default:
                        out.println("COMANDO_DESCONOCIDO");
                }
            }
        } catch (IOException e) {
            System.err.println("Error con un cliente: " + e.getMessage());
        }
    }

    private static String listarContactos() {
        synchronized (agenda) {
            if (agenda.isEmpty()) {
                return "AGENDA_VACIA";
            }
            StringJoiner sj = new StringJoiner("; ");
            for (Map.Entry<String, String> e : agenda.entrySet()) {
                sj.add(e.getKey() + ": " + e.getValue());
            }
            return sj.toString();
        }
    }
}
