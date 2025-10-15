package rentcarduoc;

public class Camion extends Vehiculo {

    private double capacidadToneladas;

    public Camion() {
    }

    public Camion(double capacidadToneladas, String idVehiculo, String modelo, double costoBaseAlquiler) {
        super(idVehiculo, modelo, costoBaseAlquiler);
        this.capacidadToneladas = capacidadToneladas;
    }

    public double getCapacidadToneladas() {
        return capacidadToneladas;
    }

    public void setCapacidadToneladas(double capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public double calcularCostoAlquiler() {
        double costo = getCostoBaseAlquiler() + (capacidadToneladas * 5000);
        return calcularPrecioIva(costo);
    }

    @Override
    public double calcularPrecioIva(double p) {
        return p * (1 + IVA);
    }

    @Override
    public String toString() {
        return "Camion{" + getModelo() + ", " + capacidadToneladas + " ton}";
    }
}
