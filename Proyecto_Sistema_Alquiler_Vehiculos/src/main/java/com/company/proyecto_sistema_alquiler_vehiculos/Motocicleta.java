
package com.company.proyecto_sistema_alquiler_vehiculos;
/**
 * Clase hija motocicleta extiende la clase Vehiculo añadiendo características de motocicleta
 */
public class Motocicleta  extends Vehiculo {
   private int cilindrada;
/**
* Constructor por defecto
*/
public Motocicleta() {
super();
}
    
/**
* Constructor parametrizado
* @param placa Identificación única de la motocicleta
* @param marca Fabricante de la motocicleta
* @param modelo Modelo específico de la motocicleta
* @param precioDia Precio por día de alquiler
* @param cilindrada Cilindrada de la motocicleta en cc
*/
public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
super(placa, marca, modelo, precioDia);
setCilindrada(cilindrada); 
    }
/**
* @return La cilindrada de la motocicleta
*/
public int getCilindrada() {
return cilindrada;
}
/**
* Establece la cilindrada con validación
* @param cilindrada La cilindrada a asignar
* @throws IllegalArgumentException Si la cilindrada es inválida
*/
public void setCilindrada(int cilindrada) throws IllegalArgumentException {
if (cilindrada <= 0 || cilindrada > 40000) {
throw new IllegalArgumentException("La cilindrada debe estar entre 1 y 40000 cc");
}else {
this.cilindrada = cilindrada;
    }
}
 /**
 * @return Representación en String de la motocicleta
 */
 @Override
public String toString() {
return ("Motocicleta" + "  "+ "Placa:"+getPlaca()+"   " + "Marca:"+ getMarca()+"   " + "Modelo:"+ getModelo()+ "   "+ "Precio por Dia"+  getPrecioDia()+"    "+ "Cilindrada:"+getCilindrada());
}
}