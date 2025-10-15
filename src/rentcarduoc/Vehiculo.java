/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentcarduoc;

/**
 *
 * @author Gabote
 */
public abstract class Vehiculo implements CalculoIva {

    private String idVehiculo;
    private String modelo;
    private double costoBaseAlquiler;
    private boolean estaDisponible;

    public Vehiculo() {
    }

    public Vehiculo(String idVehiculo, String modelo, double costoBaseAlquiler) {
        this.idVehiculo = idVehiculo;
        this.modelo = modelo;
        this.costoBaseAlquiler = costoBaseAlquiler;
        this.estaDisponible = false;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(String idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCostoBaseAlquiler() {
        return costoBaseAlquiler;
    }

    public void setCostoBaseAlquiler(double costoBaseAlquiler) {
        this.costoBaseAlquiler = costoBaseAlquiler;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    public abstract double calcularCostoAlquiler();

}
