package sistema.electrónico.de.cobro.de.pasajes;
import java.util.Scanner;
public class SistemaElectrónicoDeCobroDePasajes {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        SistemaGestion sc = new SistemaGestion();
        Subte sb = new Subte("AAS321", 50, "Los marulos");
        Colectivo cv = new Colectivo("AWQ231", 20, "Los marulos");
        Tren tr = new Tren("AGD123", 100, "Los marulos");
        sc.agregarVehiculo(sb);
        sc.agregarVehiculo(cv);
        sc.agregarVehiculo(tr);
        while (true) {            
            sc.menu(scn);
        }
        
        
        
    }
    
}
