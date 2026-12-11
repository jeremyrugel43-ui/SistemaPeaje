// Jeremy Rugel
// UIDE Ciberseguridad
// 28/06/2026

package sistemapeaje;

public class Camion extends Vehiculo {

    // Atributos
    private int valorPeajeEje = 1;
    private int numeroEjes;

    // Constructor
    public Camion(String placa, int numeroEjes) {
        super(placa);
        this.numeroEjes = numeroEjes;
    }

    // Getter
    public int getValorPeajeEje() {
        return valorPeajeEje;
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }

    // Setter
    public void setValorPeajeEje(int valorPeajeEje) {
        this.valorPeajeEje = valorPeajeEje;
    }

    public void setNumeroEjes(int numeroEjes) {
        this.numeroEjes = numeroEjes;
    }

    // Calcula el valor del peaje
    public int getValorPeaje() {
        return numeroEjes * valorPeajeEje;
    }

    // Método imprimir
    @Override
    public void imprimir() {
        System.out.println("===== CAMIÓN =====");
        System.out.println("Placa: " + placa);
        System.out.println("Número de ejes: " + numeroEjes);
        System.out.println("Valor del peaje: $" + getValorPeaje());
    }
}