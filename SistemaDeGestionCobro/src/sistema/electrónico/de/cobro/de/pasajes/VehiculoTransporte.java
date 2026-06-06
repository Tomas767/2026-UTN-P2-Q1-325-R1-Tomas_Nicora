package sistema.electrónico.de.cobro.de.pasajes;
public abstract class VehiculoTransporte {
    protected String patente;
    protected int capacidad;
    protected String empresa;

    public VehiculoTransporte(String patente, int capacidad, String empresa) {
        this.patente = patente;
        this.capacidad = capacidad;
        this.empresa = empresa;
    }
    
    public abstract double calcularCostoBase();

    @Override
    public String toString() {
        return "Patente: " + patente + "\nCapacidad: " + capacidad + "\nEmpresa: " + empresa;
    }

    public String getPatente() {
        return patente;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getEmpresa() {
        return empresa;
    }
    
    
}
