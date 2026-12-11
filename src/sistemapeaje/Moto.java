// Jeremy Rugel
// UIDE Ciberseguridad
// 28/06/2026

package sistemapeaje;

public class Moto extends Vehiculo {

    // Atributo
    private int valorPeaje = 1;

    // Constructor
    public Moto(String placa) {
        super(placa);
    }

    // Getter
    public int getValorPeaje() {
        return valorPeaje;
    }

    // Setter
    public void setValorPeaje(int valorPeaje) {
        this.valorPeaje = valorPeaje;
    }

    // Método imprimir
    @Override
    public void imprimir() {
        System.out.println("===== MOTO =====");
        System.out.println("Placa: " + placa);
        System.out.println("Valor del peaje: $" + valorPeaje);
    }
}