package ejercicio1;

public class MotorComun implements Motor{
    @Override
    public void arrancar() {
        System.out.println("arranca motor comun");
    }

    @Override
    public void acelerar() {
        System.out.println("acelera motor comun");

    }

    @Override
    public void apagar() {
        System.out.println("apagando motor comun");

    }
}
