
package com.company.proyecto_sistema_alquiler_vehiculos;
/**
 * Clase padre  vehículo en el sistema De Alquiler 
 * Contiene los atributos y métodos comunes a todos los vehículos
 */
public abstract class  Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double  precioDia;
    
    private static int contadorVehiculos = 0;      

  /**
     * Constructor por defecto
     * Incrementa el contador de vehículos
     */
    public Vehiculo() {
        contadorVehiculos++;
    }
   /**
     * Constructor parametrizado
     * @param placa Identificación del vehículo
     * @param marca Fabricante del vehículo
     * @param modelo Modelo del vehículo
     * @param precioDia Precio por día de alquiler
     */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        setPrecioDia(precioDia); 
        contadorVehiculos++;
    }    
  /**
     * @return La placa del vehículo
     */
    public String getPlaca() {
        return placa;
    }

 /**
     * @param placa La placa a asignar al vehículo
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    /**
     * @return La marca del vehículo
     */
    public String getMarca() {
        return marca;
    }
    
   /**
     * @param marca La marca a asignar al vehículo
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    /**
     * @return El modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }
    
    /**
     * @param modelo El modelo a asignar al vehículo
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    /**
     * @return El precio por día de alquiler
     */
    public double getPrecioDia() {
        return precioDia;
    }    
    /**
     * Establece el precio por día con validación
     * @param precioDia El precio por día a asignar
     * @throws IllegalArgumentException Si el precio es menor o igual a 0
     */
    public void setPrecioDia(double precioDia) throws IllegalArgumentException {
        if (precioDia < 0) {
            throw new IllegalArgumentException("El precio por día debe ser mayor a 0");
        }else {
        this.precioDia = precioDia;
    }
    }
    /**
     * @return El número total de vehículos instanciados
     */
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }
    
  /**
     * Método para calcular el costo de alquiler
     * @param dias Número de días de alquiler
     * @return El costo total del alquiler
     * @throws IllegalArgumentException Si el número de días es inválido
     */
    public double calcularCostoAlquiler(int dias) throws IllegalArgumentException {
        if (dias <= 0) {
            throw new IllegalArgumentException("El número de días debe ser mayor a 0");
        }
        return precioDia * dias;
    }
    
     /**
     * @return Muestra en String del vehículo
     */
    @Override
    public String toString() {
    return ("Vehiculo" + "  "+ "Placa:"+ getPlaca()+"   " + "Marca:"+ getMarca()+"   " + "Modelo:"+ getModelo()+ "   "+ "Precio por Dia"+  getPrecioDia());
}
}
