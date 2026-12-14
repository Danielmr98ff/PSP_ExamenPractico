package Ejercicio2;

public class main {
    public static void main(String[] args) {
        Impresora impresora = new Impresora();

        for (int i = 1; i <= 5; i++) {
            Thread hilo = new Thread(new trabajador("Trabajador " + i, impresora));
            hilo.start();
        }

    }
}
