package Ejercicio2;


class Impresora {
    private boolean ocupada = false;

    public synchronized void imprimirDocumento(String usuario, String documento) {
        while (ocupada) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

        }

        ocupada = true;
        System.out.println(usuario + " imprimiendo " + documento + "...");

        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(usuario + " ha terminado de imprimir " + documento);
        ocupada = false;
        notifyAll();
    }
}
