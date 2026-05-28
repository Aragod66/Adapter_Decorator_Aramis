package ejercicio4;

public class Carne extends AdicionalDecorator {

    public Carne(Combo combo) {
        super(combo);
    }

    @Override
    public String getDescripcion() {
        return combo.getDescripcion() + " + Carne";
    }

    @Override
    public double getPrecio() {
        return combo.getPrecio() + 1500;
    }
}