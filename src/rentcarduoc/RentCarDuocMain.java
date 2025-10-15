/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rentcarduoc;

import java.util.ArrayList;

/**
 *
 * @author Gabote
 */
public class RentCarDuocMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Sucursal sucursal = new Sucursal("001", "Sucursal Centro");

        Vehiculo auto1 = new Auto(true, "AA1111", "Toyota Corolla", 30000);
        Vehiculo auto2 = new Auto(false, "BB2222", "Nissan March", 25000);
        Vehiculo moto1 = new Moto(125, "CC3333", "Yamaha FZ", 15000);
        Vehiculo moto2 = new Moto(250, "DD4444", "Honda CBR", 18000);
        Vehiculo camion1 = new Camion(8, "EE5555", "Volvo FH", 60000);

        sucursal.agregarVehiculo(auto1);
        sucursal.agregarVehiculo(auto2);
        sucursal.agregarVehiculo(moto1);
        sucursal.agregarVehiculo(moto2);
        sucursal.agregarVehiculo(camion1);

        System.out.println("=== Vehículos en Sucursal ===");
        sucursal.getVehiculosDisponibles().forEach(v
                -> System.out.println(v + " $" + v.calcularCostoAlquiler())
        );

        System.out.println("\nTotal ingresos esperados: $" + sucursal.calcularIngresosTotales());
    }

}
