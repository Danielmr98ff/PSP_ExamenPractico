package Ejercicio1;

public class Convertidor implements Runnable {

    private final int numero;

    public Convertidor(int numero) {
        this.numero = numero;
    }

    @Override
    public void run() {
        String binario = decimalABinario(numero);
        System.out.println("Hilo " + Thread.currentThread().getName()
                + " | Decimal: " + numero + " -> Binario: " + binario);
    }

    private String decimalABinario(int n) {
        if (n == 0) {
            return "0";
        }


        boolean negativo = n < 0;
        int valor = Math.abs(n);
        StringBuilder resultado = new StringBuilder();

        while (valor > 0) {
            resultado.insert(0, valor % 2);
            valor = valor / 2;
        }

        return negativo ? "-" + resultado : resultado.toString();
    }
}
