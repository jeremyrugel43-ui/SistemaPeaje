// Jeremy Rugel
// UIDE Ciberseguridad
// 28/06/2026
package sistemapeaje;

public class Vehiculo {

    // Atributo
    protected String placa;

    // Constructor
    public Vehiculo(String placa) {
        this.placa = placa;
    }

    // Getter
    public String getPlaca() {
        return placa;
    }

    // Setter
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    // Método para imprimir la información
    public void imprimir() {
        System.out.println("Placa: " + placa);
    }
}