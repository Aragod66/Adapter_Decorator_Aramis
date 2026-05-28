package ejercicio3;
import java.io.File;

public abstract class ReportDecorator implements Reporte {

    protected Reporte reporte;

    public ReportDecorator(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public void export(File file) {
        reporte.export(file);
    }
}