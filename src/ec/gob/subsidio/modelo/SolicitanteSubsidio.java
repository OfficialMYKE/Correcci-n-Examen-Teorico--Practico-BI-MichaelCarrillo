package ec.gob.subsidio.modelo;

import java.util.Scanner;

public class SolicitanteSubsidio {
    //Atributos privados
    private String nombreCompleto;
    private String cedula;
    private double ingresosMensuales;
    private int cantidadVehiculos;
    private boolean viveEnEcuador;

    //Constructor:
    public SolicitanteSubsidio(String nombreCompleto, String cedula, double ingresosMensuales, int cantidadVehiculos, boolean viveEnEcuador){
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.ingresosMensuales = ingresosMensuales;
        this.cantidadVehiculos = cantidadVehiculos;
        this.viveEnEcuador = viveEnEcuador;
    }

    //Métodos
    //Getters
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public double getIngresosMensuales() {
        return ingresosMensuales;
    }

    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }

    public boolean getViveEnEcuador() {
        return viveEnEcuador;
    }

    //Validaciones:
    //Setters

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setViveEnEcuador(boolean viveEnEcuador) {
        this.viveEnEcuador = viveEnEcuador;
    }

    public void setIngresosMensuales(double ingresosMensuales){
        if (ingresosMensuales >= 470){
            this.ingresosMensuales = ingresosMensuales;
        }
    }

    public void setCantidadVehiculos(int cantidadVehiculos){
        if (cantidadVehiculos >= 1){
            this.cantidadVehiculos = cantidadVehiculos;
        }
    }

    public boolean subsidioAprobado(){
        if (ingresosMensuales <= 1200.00 && cantidadVehiculos <2 && viveEnEcuador){
            return true;
        }
        return false;
    }

    public void generarResultado(){
        System.out.println("==== Resultado de la evaluación ====");
        if (subsidioAprobado()){
            System.out.println("Subcidio aprobaso: Cumple con todos los requesitos establecidos por el Gobierno del Ecuador");
        }
        else {
            System.out.println("Subcidio rechazadoo: No cumple con todos los requesitos establecidos por el Gobierno del Ecuador");
            if (ingresosMensuales > 1200.00){
                System.out.println("- Los ingresos mensuales exceden el permitido: $" +ingresosMensuales);
            }
            if (cantidadVehiculos >1){
                System.out.println("- La cantidad de vehiculos exceden el permitido: " +cantidadVehiculos+ " Vehiculos");
            }
            if (!viveEnEcuador){
                System.out.println("- " +nombreCompleto+ ". No es recidente en Ecuador");
            }
        }
    }

    @Override
    public String toString() {
        return "==== Datos del solicitante ====" + System.lineSeparator() +
                "Nombre: " + nombreCompleto + System.lineSeparator() +
                "Cédula: " + cedula + System.lineSeparator() +
                "Ingresos mensuales: $" + ingresosMensuales + System.lineSeparator() +
                "Cantidad de vehículos: " + cantidadVehiculos + System.lineSeparator() +
                "Vive en Ecuador: " + viveEnEcuador;
    }

    public static void mostrarReglasSubsidio(){
        System.out.println("==== Reglas para obtener el subsidio ====");
        System.out.println("1. Tener ingresos mensuales menores o iguales a $1,200.");
        System.out.println("2. No poseer mas de un vehiculo registrado.");
        System.out.println("tener residencia en Ecuador.");
        System.out.println("==================================");
    }

    public void calcularConsumoMensual(){
        System.out.println("==== Calculo de consumo mensual ====");
        System.out.println("Consumo mensual estimado (sin km extra): 10.0 galones");
    }
    public void calcularConsumoMensual(double kmExtra){
        kmExtra = (kmExtra + 40)/40;
        System.out.println("Consumo mensual estimado (80 km adicionales): " +kmExtra+ " galones");
    }
}
