package Ejercicio2;

class trabajador implements Runnable {
    private final String nombre;
    private final Impresora impresora;

    public trabajador(String nombre, Impresora impresora) {
        this.nombre = nombre;
        this.impresora = impresora;

    }

    @Override
    public void run() {
        impresora.imprimirDocumento(nombre, "Documento 1");
        impresora.imprimirDocumento(nombre, "Documento 2");
    }
}