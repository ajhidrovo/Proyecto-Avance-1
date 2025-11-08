
package com.company.proyecto_sistema_alquiler_vehiculos;
/**
 * Clase hija  coche extiende la clase Vehiculo añadiendo características de coches
 */
public class Coche extends Vehiculo {
private int numPuertas;
 /**
 * Constructor por defecto
 */
 public Coche() {
 super();
 }
 /**
 * Constructor parametrizado
 * @param placa Identificación del coche
 * @param marca Fabricante del coche
 * @param modelo Modelo del coche
 * @param precioDia Precio por día de alquiler
 * @param numPuertas Número de puertas del coche
 */
 public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
 super(placa, marca, modelo, precioDia);
 setNumPuertas(numPuertas); 
 }
/**
* @return El número de puertas del coche
*/
public int getNumPuertas() {
return numPuertas;
}
/**
* Establece el número de puertas con validación
* @param numPuertas El número de puertas a asignar
* @throws IllegalArgumentException Si el número de puertas es inválido
*/
public void setNumPuertas(int numPuertas) throws IllegalArgumentException {
if (numPuertas <= 0 || numPuertas > 6) {
throw new IllegalArgumentException("El número de puertas debe estar entre 1 y 6");
}
this.numPuertas = numPuertas;
}
 
/**
* @return Muestra en String del coche
*/
@Override
public String toString() {
return ("Coche" + "  "+ "Placa:"+getPlaca()+"   " + "Marca:"+ getMarca()+"   " + "Modelo:"+ getModelo()+ "   "+ "Precio por Dia"+  getPrecioDia()+"    "+ "Numero de puertas:"+getNumPuertas());
}
}
