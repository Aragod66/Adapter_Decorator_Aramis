package ejercicio4;

public class Queso extends AdicionalDecorator {

    public Queso(Combo combo) {
        super(combo);
    }

    @Override
    public String getDescripcion() {
        return combo.getDescripcion() + " + Queso";
    }

    @Override
    public double getPrecio() {
        return combo.getPrecio() + 700;
    }
}