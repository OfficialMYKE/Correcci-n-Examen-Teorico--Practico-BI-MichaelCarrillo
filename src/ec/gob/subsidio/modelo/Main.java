package ec.gob.subsidio.modelo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SolicitanteSubsidio.mostrarReglasSubsidio();
        Scanner sc = new Scanner(System.in);

        SolicitanteSubsidio solicitud1 = new SolicitanteSubsidio("","",0.00, 0,true);
        System.out.println("==== Datos del solicitante ====");
        System.out.println("Ingrese su nombre completo: ");
        solicitud1.setNombreCompleto(sc.nextLine());
        System.out.println("Ingrese su cedula: ");
        solicitud1.setCedula(sc.nextLine());
        System.out.println("Ingrese sus ingresos mensuales: ");
        solicitud1.setIngresosMensuales(sc.nextDouble());
        System.out.println("Ingrese la cantidad de vehiculos registrados: ");
        solicitud1.setCantidadVehiculos(sc.nextInt());
        System.out.println("¿Vive en Ecuador? (true/false): ");
        solicitud1.setViveEnEcuador(sc.nextBoolean());

        solicitud1.toString();
        solicitud1.generarResultado();
        solicitud1.calcularConsumoMensual();
        solicitud1.calcularConsumoMensual(80);
    }
}
