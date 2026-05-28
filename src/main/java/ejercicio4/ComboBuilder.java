package ejercicio4;

public class ComboBuilder {

    private Combo combo;

    public ComboBuilder crearComboBasico() {
        combo = new ComboBasico();
        return this;
    }

    public ComboBuilder crearComboFamiliar() {
        combo = new ComboFamiliar();
        return this;
    }

    public ComboBuilder crearComboEspecial() {
        combo = new ComboEspecial();
        return this;
    }

    public ComboBuilder agregarTomate() {
        combo = new Tomate(combo);
        return this;
    }

    public ComboBuilder agregarPapas() {
        combo = new Papas(combo);
        return this;
    }

    public ComboBuilder agregarCarne() {
        combo = new Carne(combo);
        return this;
    }

    public ComboBuilder agregarQueso() {
        combo = new Queso(combo);
        return this;
    }

    public Combo build() {
        return combo;
    }
}
