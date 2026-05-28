package ejercicio3;
import java.io.File;

public class NoSobrescribirDecorator extends ReportDecorator {

    public NoSobrescribirDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void export(File file) {

        if (file.exists()) {
            throw new IllegalArgumentException(
                    "El archivo ya existe..."
            );
        }

        super.export(file);
    }
}