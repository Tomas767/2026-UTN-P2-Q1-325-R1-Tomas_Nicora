package sistema.electrónico.de.cobro.de.pasajes;

public abstract class tipoPasaje implements pasaje {

   protected double costo;

    public tipoPasaje() {
    }
    @Override
    public double CalcularcostoFinal(double costoBase) {
          return (this.costo * costoBase);
    }

    @Override
    public String toString() {
        return "Tipo pasaje: " +  getClass();
    }
}
