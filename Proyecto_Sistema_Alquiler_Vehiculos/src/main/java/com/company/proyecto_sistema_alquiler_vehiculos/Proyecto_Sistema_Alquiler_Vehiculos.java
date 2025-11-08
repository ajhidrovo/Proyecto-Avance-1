package com.company.proyecto_sistema_alquiler_vehiculos;
import java.util.InputMismatchException;
import java.util.Scanner;
/**
 * Clase principal
 *Contiene la lógica y dinamica por consola, demuestra  de funcionalidades
 */
public class Proyecto_Sistema_Alquiler_Vehiculos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Coche coche1 = new Coche("AQC123", "Chevrolet", "Spark", 35.5, 4);
        Coche coche2 = new Coche("XYZ987", "Kia", "Rio", 35.0, 4);
        Motocicleta moto1 = new Motocicleta("MOT466", "Yamaha", "R17", 30.0, 200);
        
        System.out.println("Vehiculos disponibles:");
        System.out.println("1. " + coche1);
        System.out.println("2. " + coche2);
        System.out.println("3. " + moto1);
        System.out.println("Total de vehiculos: " + Vehiculo.getContadorVehiculos());
        
        try {
            System.out.print("\nIngrese la placa del vehiculo a alquilar: ");
            String placa = scanner.nextLine();
            
            System.out.print("Ingrese el numero de dias de alquiler: ");
            int numeroDeDias = scanner.nextInt();
            
            
            // Buscar el vehículo por placa y calcular costo
            Vehiculo vehiculoSeleccionado = null;
            if (placa.equals(coche1.getPlaca())) vehiculoSeleccionado = coche1;
            else if (placa.equals(coche2.getPlaca())) vehiculoSeleccionado = coche2;
            else if (placa.equals(moto1.getPlaca())) vehiculoSeleccionado = moto1;
            
            if (vehiculoSeleccionado != null) {
                double costo = vehiculoSeleccionado.calcularCostoAlquiler(numeroDeDias);
                System.out.println("Alquiler exitoso del vehiculo con placa: " + placa + 
                                 " por " + numeroDeDias + " días.");
                System.out.println("Costo total: $" + costo);
            } else {
                System.out.println("Error: No se encontro un vehiculo con la placa " + placa);
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un numero valido para los dias.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}