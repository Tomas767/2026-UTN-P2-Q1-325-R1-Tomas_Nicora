package sistema.electrónico.de.cobro.de.pasajes;

import java.util.Scanner;

public class Colectivo extends VehiculoTransporte{

    public Colectivo(String patente, int capacidad, String empresa) {
        super(patente, capacidad, empresa);
    }

    @Override
    public double calcularCostoBase() {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese valor:");
        return scn.nextDouble();
    }

    
}
