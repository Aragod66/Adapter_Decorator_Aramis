package ejercicio3;
import java.io.File;

public class Main {

    public static void main(String[] args) {

        File archivo = new File("reporte.txt");

        // Crea el archivo
        Reporte reporte1 =
                new SobrescribirDecorator(
                         new Report("Primer contenido")
                );

        reporte1.export(archivo);

        // Intenta exportar sin sobrescribir
        Reporte reporte2 =
                new NoSobrescribirDecorator(
                        new Report("Segundo contenido")
                );

        try {
            reporte2.export(archivo);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}