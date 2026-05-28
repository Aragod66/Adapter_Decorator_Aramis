package ejercicio1;

import org.testng.annotations.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.testng.Assert.assertEquals;

public class TestMotores {

    @Test
    public void testAdapter() {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        System.setOut(new PrintStream(output));

        Motor motorElectrico =
                new MotorElectricoAdapter();

        motorElectrico.arrancar();
        motorElectrico.acelerar();
        motorElectrico.apagar();

        String salto = System.lineSeparator();

        String esperado =
                "conectando y activando motor electrico" + salto +
                        "acelerando motor electrico" + salto +
                        "deteniendo y desconectando motor electrico";

        assertEquals(
                output.toString().trim(),
                esperado
        );
    }
}