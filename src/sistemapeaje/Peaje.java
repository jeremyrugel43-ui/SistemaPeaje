// Jeremy Rugel
// UIDE Ciberseguridad
// 28/06/2026

package sistemapeaje;

import java.util.ArrayList;

public class Peaje {

    // Atributos
    private String nombre;
    private String departamento;
    private int totalPeaje = 0;
    private int totalCamiones = 0;
    private int totalMotos = 0;
    private int totalCarros = 0;

    // Lista de vehículos
    private ArrayList<Vehiculo> vehiculos;

    // Constructor
    public Peaje(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
        vehiculos = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    // Agregar vehículo
    public void añadirVehiculo(Vehiculo vehiculo) {

        vehiculos.add(vehiculo);

        if (vehiculo instanceof Carro) {
            totalPeaje += ((Carro) vehiculo).getValorPeaje();
            totalCarros++;

        } else if (vehiculo instanceof Moto) {
            totalPeaje += ((Moto) vehiculo).getValorPeaje();
            totalMotos++;

        } else if (vehiculo instanceof Camion) {
            totalPeaje += ((Camion) vehiculo).getValorPeaje();
            totalCamiones++;
        }
    }

    // Imprimir reporte
    public void imprimir() {

        System.out.println("=================================");
        System.out.println("        SISTEMA DE PEAJE");
        System.out.println("=================================");
        System.out.println("Peaje: " + nombre);
        System.out.println("Departamento: " + departamento);

        System.out.println("\nVehículos registrados:\n");

        for (Vehiculo v : vehiculos) {
            v.imprimir();
            System.out.println("----------------------------");
        }

        System.out.println("Total carros: " + totalCarros);
        System.out.println("Total motos: " + totalMotos);
        System.out.println("Total camiones: " + totalCamiones);

        System.out.println("\nTOTAL RECAUDADO: $" + totalPeaje);
    }
}