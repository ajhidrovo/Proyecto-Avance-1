
package com.company.proyecto_sistema_alquiler_vehiculos;
/**
 * Excepción personalizada para manejar datos inválidos en el sistema DevRental
 */
public class DatosInvalidosException extends Exception {
        /**
     * Constructor con mensaje personalizado
     * @param mensaje Detalle del error
     */
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    } 

}
