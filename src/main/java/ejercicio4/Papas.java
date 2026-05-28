package ejercicio4;

public class Papas extends AdicionalDecorator {

    public Papas(Combo combo) {
        super(combo);
    }

    @Override
    public String getDescripcion() {
        return combo.getDescripcion() + " + Papas";
    }

    @Override
    public double getPrecio() {
        return combo.getPrecio() + 1000;
    }
}