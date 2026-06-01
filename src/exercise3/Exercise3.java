package exercise3;

import java.util.Scanner;

public class Exercise3 {

    private Cuenta cuenta;

    public static void main(String[] args) {

        Exercise3 ejercicio = new Exercise3();
        ejercicio.menu();

    }

    public void menu() {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== BANCO POO =====");
            System.out.println("1. Apertura de Cuenta");
            System.out.println("2. Transferencia");
            System.out.println("3. Cajero Automático");
            System.out.println("4. Cierre de Mes");
            System.out.println("5. Salir");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    abrirCuenta(sc);
                    break;

                case 2:
                    transferencia(sc);
                    break;

                case 3:
                    cajero(sc);
                    break;

                case 4:
                    cierreMes();
                    break;

                case 5:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("Opción inválida.");

            }

        } while (opcion != 5);
    }

    public void abrirCuenta(Scanner sc) {

        sc.nextLine();

        System.out.print("Nombres: ");
        String nombres = sc.nextLine();

        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        String representante = "";

        if (edad < 18) {
            System.out.print("Nombre del representante: ");
            representante = sc.nextLine();
        }

        Cliente cliente =
                new Cliente(nombres, apellidos, edad, representante);

        System.out.println("1. Cuenta Ahorro");
        System.out.println("2. Cuenta Corriente");

        int tipo = sc.nextInt();

        System.out.print("Monto inicial: ");
        double saldo = sc.nextDouble();

        if (tipo == 1) {

            cuenta = new CuentaAhorro(cliente, saldo);

        } else {

            if (saldo < 200000) {
                System.out.println("La cuenta corriente requiere mínimo $200000");
                return;
            }

            cuenta = new CuentaCorriente(cliente, saldo);
        }

        System.out.println("Cuenta creada correctamente.");
    }

    public void transferencia(Scanner sc) {

        if (cuenta == null) {
            System.out.println("Debe abrir una cuenta primero.");
            return;
        }

        System.out.print("Monto a transferir: ");
        double monto = sc.nextDouble();

        cuenta.retirar(monto);

        System.out.println("Transferencia realizada.");
        System.out.println("Saldo actual: $" + cuenta.getSaldo());
    }

    public void cajero(Scanner sc) {

        if (cuenta == null) {
            System.out.println("Debe abrir una cuenta primero.");
            return;
        }

        System.out.print("Monto a retirar: ");
        double monto = sc.nextDouble();

        cuenta.retirar(monto);

        System.out.println("Retiro realizado.");
        System.out.println("Saldo actual: $" + cuenta.getSaldo());
    }

    public void cierreMes() {

        if (cuenta == null) {
            System.out.println("Debe abrir una cuenta primero.");
            return;
        }

        cuenta.cierreMes();

        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}
