package ejerinteglab1;

public class OrniAzul extends papaCastor {

    private final Double propulsion;

    public OrniAzul(Double propulsion, Double longitudCola, Double velocidadNado) {
        super(longitudCola, velocidadNado);
        this.propulsion = propulsion;
    }

    @Override
    public double getNadar() {
        return super.getNadar();
    }
    
    public double getPropulsion() {
        return propulsion;
    }

    @Override
    public String toString() {
        return "OrniAzul{" + "propulsion=" + propulsion + '}';
    }
    
}
