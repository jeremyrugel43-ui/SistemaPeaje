// Jeremy Rugel
// UIDE Ciberseguridad
// 28/06/2026

package sistemapeaje;

public class Main {

    public static void main(String[] args) {

        // Crear el peaje
        Peaje peaje = new Peaje("Peaje Norte", "Pichincha");

        // Crear vehículos
        Carro carro1 = new Carro("ABC-123");
        Moto moto1 = new Moto("XYZ-456");
        Camion camion1 = new Camion("CAM-789", 5);
        Camion camion2 = new Camion("TRK-321", 3);

        // Registrar vehículos en el peaje
        peaje.añadirVehiculo(carro1);
        peaje.añadirVehiculo(moto1);
        peaje.añadirVehiculo(camion1);
        peaje.añadirVehiculo(camion2);

        // Mostrar reporte
        peaje.imprimir();
    }
}