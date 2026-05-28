package ejercicio4;

public class Tomate extends AdicionalDecorator {

    public Tomate(Combo combo) {
        super(combo);
    }

    @Override
    public String getDescripcion() {
        return combo.getDescripcion() + " + Tomate";
    }

    @Override
    public double getPrecio() {
        return combo.getPrecio() + 500;
    }
}