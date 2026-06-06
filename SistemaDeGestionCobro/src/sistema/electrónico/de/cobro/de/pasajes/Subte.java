package sistema.electrónico.de.cobro.de.pasajes;
import java.util.Scanner;
public class Subte extends VehiculoTransporte{

    public Subte(String patente, int capacidad, String empresa) {
        super(patente, capacidad, empresa);
    }

    @Override
    public double calcularCostoBase() {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese valor:");
        return scn.nextDouble();
    }

    @Override
    public String toString() {
        return super.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}
