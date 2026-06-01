package exercise2;

import java.util.Scanner;

public class Exercise2 {

    private static final double VALOR_DIA = 25000;
    private static final double IVA = 0.19;

    public static void main(String[] args) {

        Exercise2 ejercicio = new Exercise2();
        ejercicio.ejecutar();

    }

    public void ejecutar() {

        Scanner entrada = new Scanner(System.in);

        System.out.println("===== SISTEMA DE ALQUILER DE AMARRES =====");

        System.out.print("Nombre del cliente: ");
        String nombre = entrada.nextLine();

        System.out.print("Documento: ");
        String documento = entrada.nextLine();

        System.out.print("Cantidad de amarres alquilados: ");
        int cantidadAmarres = entrada.nextInt();
        entrada.nextLine();

        Cliente cliente = new Cliente(nombre, documento, cantidadAmarres);

        System.out.print("Matrícula del barco: ");
        String matricula = entrada.nextLine();

        System.out.print("Eslora del barco (metros): ");
        double eslora = entrada.nextDouble();

        System.out.print("Año de fabricación: ");
        int anioFabricacion = entrada.nextInt();

        Barco barco = new Barco(matricula, eslora, anioFabricacion);

        System.out.print("Cantidad de días de alquiler: ");
        int dias = entrada.nextInt();

        double subtotal = calcularSubtotal(dias);
        double impuestos = calcularImpuestos(subtotal);
        double total = subtotal + impuestos;

        imprimirRecibo(cliente, barco, dias, subtotal, impuestos, total);

        entrada.close();
    }

    public double calcularSubtotal(int dias) {
        return dias * VALOR_DIA;
    }

    public double calcularImpuestos(double subtotal) {
        return subtotal * IVA;
    }

    public void imprimirRecibo(
            Cliente cliente,
            Barco barco,
            int dias,
            double subtotal,
            double impuestos,
            double total) {

        System.out.println("\n========================================");
        System.out.println("          RECIBO DE ALQUILER");
        System.out.println("========================================");

        System.out.println("\nDATOS DEL CLIENTE");
        System.out.println("Nombre: " + cliente.getNombre());
        System.out.println("Documento: " + cliente.getDocumento());
        System.out.println("Amarres alquilados: " + cliente.getCantidadAmarres());

        System.out.println("\nDATOS DEL BARCO");
        System.out.println("Matrícula: " + barco.getMatricula());
        System.out.println("Eslora: " + barco.getEslora() + " metros");
        System.out.println("Año de fabricación: " + barco.getAnioFabricacion());

        System.out.println("\nDETALLE DEL ALQUILER");
        System.out.println("Días ocupados: " + dias);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA (19%): $" + impuestos);
        System.out.println("TOTAL A PAGAR: $" + total);

        System.out.println("========================================");
    }
}
