package ejercicio4;

public abstract class AdicionalDecorator implements Combo {

    protected Combo combo;

    public AdicionalDecorator(Combo combo) {
        this.combo = combo;
    }
}