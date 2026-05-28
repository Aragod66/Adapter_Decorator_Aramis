package ejercicio2;

import java.awt.*;

public class Graphics2DAdapter implements Panel{
    Graphics2D graphics2D;

    public Graphics2DAdapter(Graphics2D graphics2D) {
        this.graphics2D = graphics2D;
    }

    @Override
    public void dibujarCirculo(int x, int y, int ancho, int alto) {
        graphics2D.drawOval(x, y, ancho, alto);
    }

    @Override
    public void dibujarLinea(int x, int y, int largo, int alto) {
        graphics2D.drawLine(x, y, x + largo, y + alto);
    }

    @Override
    public void dibujarTexto(String texto, int x, int y) {
        graphics2D.drawString(texto, x, y);
    }

}
