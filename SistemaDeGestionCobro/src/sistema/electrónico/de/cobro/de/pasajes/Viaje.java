package sistema.electrónico.de.cobro.de.pasajes;
public class Viaje {
    private String nombrePasajero;
    private tipoPasaje pasaje;
    private double costoViaje;

    public double getCostoViaje() {
        return costoViaje;
    }

    private VehiculoTransporte vehiculo;

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public tipoPasaje getPasaje() {
        return pasaje;
    }

    public VehiculoTransporte getVehiculo() {
        return vehiculo;
    }

    public void setNombrePasajero(String nombrePasajero) {
        this.nombrePasajero = nombrePasajero;
    }

    public void setPasaje(tipoPasaje pasaje) {
        this.pasaje = pasaje;
    }

    public void setVehiculo(VehiculoTransporte vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Viaje(String nombrePasajero, tipoPasaje pasaje, VehiculoTransporte vehiculo) {
        this.nombrePasajero = nombrePasajero;
        this.pasaje = pasaje;
        this.vehiculo = vehiculo;
        
        costoViaje = pasaje.CalcularcostoFinal(vehiculo.calcularCostoBase());
    }

    @Override
    public String toString() {
        return "Viaje{\nnombrePasajero=" + nombrePasajero + "\npasaje=" + pasaje + "\nvehiculo=" + vehiculo + '}';
    }
     
    
}
