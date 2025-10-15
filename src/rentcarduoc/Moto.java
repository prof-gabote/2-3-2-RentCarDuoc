/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentcarduoc;

/**
 *
 * @author Gabote
 */
public class Moto extends Vehiculo {

    private int cilindrada;

    public Moto() {
    }

    public Moto(int cilindrada, String idVehiculo, String modelo, double costoBaseAlquiler) {
        super(idVehiculo, modelo, costoBaseAlquiler);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularCostoAlquiler() {
        double costo = getCostoBaseAlquiler();

        if (cilindrada > 150) {
            costo *= 1.10; // 10% más por ser de mayor cilindrada
        }

        return calcularPrecioIva(costo);
    }

    @Override
    public double calcularPrecioIva(double p) {
        return p * (1 + IVA);
    }

    @Override
    public String toString() {
        return "Moto{" + getModelo() + ", " + cilindrada + "cc}";
    }
}
