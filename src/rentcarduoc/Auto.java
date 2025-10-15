/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentcarduoc;

/**
 *
 * @author Gabote
 */
public class Auto extends Vehiculo {

    private boolean esAutomatico;

    public Auto() {
    }

    public Auto(boolean esAutomatico) {
        this.esAutomatico = esAutomatico;
    }

    public Auto(boolean esAutomatico, String idVehiculo, String modelo, double costoBaseAlquiler) {
        super(idVehiculo, modelo, costoBaseAlquiler);
        this.esAutomatico = esAutomatico;
    }

    @Override
    public double calcularCostoAlquiler() {
        return this.esAutomatico
                ? calcularPrecioIva(super.getCostoBaseAlquiler()) * 1.2
                : calcularPrecioIva(super.getCostoBaseAlquiler());
    }

    @Override
    public double calcularPrecioIva(double p) {
        return p * 1.19;
    }

    @Override
    public String toString() {
        return "Auto{"
                + getModelo() + ", "
                + (esAutomatico ? "Automático" : "Manual")
                + "}";
    }

}
