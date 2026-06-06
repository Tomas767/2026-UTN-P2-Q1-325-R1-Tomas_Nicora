package sistema.electrónico.de.cobro.de.pasajes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class SistemaGestion {
    private ArrayList<Viaje> Viajes;
    private ArrayList<VehiculoTransporte> vehiculos;
    private double ganancias;

    public SistemaGestion() {
        this.Viajes = new ArrayList<>();
        this.vehiculos = new ArrayList<>();
        ganancias = 0;
    }
    
    public void agregarVehiculo(VehiculoTransporte v){
        if(v != null){
            vehiculos.add(v);
        }else{
            System.out.println("Vehiculo no valido");
        }
    }
    public void menu(Scanner scn){
        String msg = "1.Registrar nuevo viaje\n2.Mostrar viajes realizardos\n3.Ordenar viajes por costo\n4.Ordenar los viajes por nombre de pasajero\n5.Mostrar total recaudado\nSeleccion: ";
        System.out.println("------Bienvenido a la gestion de viajes------\n");
        System.out.println(msg);
        
        switch (scn.nextInt()) {
            case 1:
                Viaje v = registrarViaje(scn);
                System.out.println(v);
                ganancias += v.getCostoViaje();
                Viajes.add(v);
                System.out.println("Viaje agregado con exito");
                break;
            case 2:
                if(Viajes.isEmpty()){
                    System.out.println("No se realizaron viajes");
                }else{
                    for (Viaje Viaje1 : Viajes) {
                        System.out.println(Viaje1);
                    }
                }
                break;
            case 3:
                if(Viajes.isEmpty()){
                    Collections.sort(Viajes, Comparator.comparing(Viaje::getCostoViaje));
        
                    for (Viaje Ve : Viajes) {
                        System.out.println(Ve.toString());
                    }
                }
                break;
            case 4:
                if(Viajes.isEmpty()){
                    Collections.sort(Viajes, Comparator.comparing(Viaje::getNombrePasajero));
        
                    for (Viaje Ve : Viajes) {
                        System.out.println(Ve.toString());
                    }
                }                
            default:
                System.out.println("Envie una opcion correcta");
        }
        
    }
    
    public Viaje registrarViaje(Scanner scn){
        String nombre;
        String op;
        tipoPasaje pasaje;
        VehiculoTransporte vSeleccionado = null;
        System.out.println("Nombre: ");
        nombre = scn.next();
        System.out.println("Tipo pasaje(ESTUDIANTE, COMUN, JUBILADO: ");
        op = scn.next();
        switch (op.toUpperCase()) {
            case "ESTUDIANTE" -> pasaje = new PasajeEstudiante();
            case "JUBILADO" -> pasaje = new PasajeJubilado();
            case "COMUN" -> pasaje = new PasajeComun();
            default -> throw new AssertionError();
        }
        for(VehiculoTransporte v : vehiculos){
            System.out.println(v);
        }
        System.out.println("Selecciona uno de nuestro vehiculos(escriba Patente): ");
        op = scn.next().toUpperCase();
        for(VehiculoTransporte v : vehiculos){
            if(v.getPatente().equals(op)){
                vSeleccionado = v;
            }
        }
        
        Viaje vi = new Viaje(nombre, pasaje, vSeleccionado);
        return vi;
    }
    
}
