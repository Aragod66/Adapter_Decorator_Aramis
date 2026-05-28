package ejercicio3;
import java.io.File;

public class SobrescribirDecorator extends ReportDecorator {

    public SobrescribirDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void export(File file) {
        // Exporta directamente, sobrescribiendo
        super.export(file);
    }
}