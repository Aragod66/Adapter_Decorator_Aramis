package ejercicio1;

public class MotorEconomico implements Motor{
    @Override
    public void arrancar() {
        System.out.println("arranca motor economico");
    }

    @Override
    public void acelerar() {
        System.out.println("acelera motor economico");

    }
    @Override
    public void apagar() {
        System.out.println("apagando motor economico");

    }
}
