package ejercicio4;

public abstract class ComboBase implements Combo {

    protected String descripcion;
    protected double precio;

    @Override
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public double getPrecio() {
        return precio;
    }
}
