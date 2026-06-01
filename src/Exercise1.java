import java.util.Scanner;

public class Exercise1 {

    public void ejecutar() {

        Scanner entrada = new Scanner(System.in);

        String nombres;
        String apellidos;
        String documento;
        String direccion;
        String telefono;

        int carrera;
        int semestre;

        double totalPagar = 0;
        double matriculaBase = 1500;

        System.out.println("===== SISTEMA DE MATRÍCULA =====");

        System.out.println("Seleccione una carrera:");
        System.out.println("1. Ingeniería de Sistemas");
        System.out.println("2. Administración de Empresas");
        System.out.println("3. Licenciatura en Educación Física");
        carrera = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Nombres: ");
        nombres = entrada.nextLine();

        System.out.print("Apellidos: ");
        apellidos = entrada.nextLine();

        System.out.print("Documento: ");
        documento = entrada.nextLine();

        System.out.print("Dirección: ");
        direccion = entrada.nextLine();

        System.out.print("Teléfono: ");
        telefono = entrada.nextLine();

        System.out.print("Semestre actual: ");
        semestre = entrada.nextInt();

        System.out.print("¿Estudia en línea sin materias aplazadas? (S/N): ");
        char cursoLinea = entrada.next().charAt(0);

        if (cursoLinea == 'S' || cursoLinea == 's') {

            totalPagar = matriculaBase;

            if (semestre >= 5) {
                totalPagar += matriculaBase * 0.05;
            }

        } else {

            System.out.print("Cantidad de créditos matriculados: ");
            int creditosSemestre = entrada.nextInt();

            System.out.print("Cantidad de créditos perdidos: ");
            int creditosPerdidos = entrada.nextInt();

            double valorCredito;

            if (semestre >= 1 && semestre <= 3) {
                valorCredito = 20;
            } else if (semestre >= 4 && semestre <= 6) {
                valorCredito = 25;
            } else {
                valorCredito = 30;
            }

            totalPagar = (creditosSemestre + creditosPerdidos) * valorCredito;
        }

        String nombreCarrera;

        switch (carrera) {
            case 1:
                nombreCarrera = "Ingeniería de Sistemas";
                break;
            case 2:
                nombreCarrera = "Administración de Empresas";
                break;
            case 3:
                nombreCarrera = "Licenciatura en Educación Física";
                break;
            default:
                nombreCarrera = "No definida";
        }

        System.out.println("\n========== RECIBO DE INSCRIPCIÓN ==========");
        System.out.println("Nombre: " + nombres + " " + apellidos);
        System.out.println("Documento: " + documento);
        System.out.println("Dirección: " + direccion);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Carrera: " + nombreCarrera);
        System.out.println("Semestre: " + semestre);
        System.out.println("Valor a pagar: $" + totalPagar);
        System.out.println("===========================================");
    }
}
