/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentcarduoc;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Gabote
 */
public class Sucursal {

    private String idSucursal;
    private String nombre;
    private List<Vehiculo> vehiculosDisponibles;

    public Sucursal() {
    }

    public Sucursal(String idSucursal, String nombre) {
        this.idSucursal = idSucursal;
        this.nombre = nombre;
        this.vehiculosDisponibles = new ArrayList<>();
    }

    public String getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(String idSucursal) {
        this.idSucursal = idSucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Vehiculo> getVehiculosDisponibles() {
        return vehiculosDisponibles;
    }

    public void setVehiculosDisponibles(List<Vehiculo> vehiculosDisponibles) {
        this.vehiculosDisponibles = vehiculosDisponibles;
    }

    public void agregarVehiculo(Vehiculo v) {
        if (v != null && v.getIdVehiculo() != null && !v.getIdVehiculo().isEmpty()) {
            boolean existe = vehiculosDisponibles.stream()
                    .anyMatch(item -> item.getIdVehiculo().equalsIgnoreCase(v.getIdVehiculo()));
            if (!existe) {
                v.setIdVehiculo(v.getIdVehiculo().toUpperCase());
                vehiculosDisponibles.add(v);
            }
        }

    }

    public double calcularIngresosTotales() {
        return this.vehiculosDisponibles.stream().mapToDouble(
                v -> v.calcularCostoAlquiler()
        ).sum();
    }

}
