package ejercicio4;

public class Main {

    public static void main(String[] args) {

        // Combo 1
        Combo combo1 = new ComboBuilder()
                .crearComboBasico()
                .agregarQueso()
                .agregarTomate()
                .build();

        // Combo 2
        Combo combo2 = new ComboBuilder()
                .crearComboEspecial()
                .agregarCarne()
                .agregarPapas()
                .build();

        System.out.println("PEDIDO 1");
        System.out.println(combo1.getDescripcion());
        System.out.println("Precio: $" + combo1.getPrecio());

        System.out.println("\nPEDIDO 2");
        System.out.println(combo2.getDescripcion());
        System.out.println("Precio: $" + combo2.getPrecio());
    }
}