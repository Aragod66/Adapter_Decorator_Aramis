package ejercicio5;

import ejercicio5.modelo.Concurso;
import ejercicio5.modelo.ConcursoBase;
import ejercicio5.modelo.ConcursoConEmailDecorator;
import ejercicio5.modelo.Participante;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.LocalDate;

public class ConcursoConEmailDecoratorTest {

    @Test
    public void deberiaInscribirYEnviarMail() {

        // Arrange
        FakeInscripcionRepository repo =
                new FakeInscripcionRepository();

        FakeEmailSender emailSender =
                new FakeEmailSender();

        // OJO:
        // el concurso empieza AYER
        // para no sumar puntos y evitar MySQL
        ConcursoBase concurso =
                new ConcursoConEmailDecorator(
                        new Concurso(
                                LocalDate.now().minusDays(1),
                                LocalDate.now().plusDays(10)
                        ),
                        emailSender
                );

        Participante participante =
                new Participante(
                        "Juan",
                        "juan@gmail.com"
                );

        participante.setIdParticipante(1);

        // Act
        concurso.inscribir(
                participante,
                repo
        );

        // Assert
        Assert.assertTrue(
                repo.seGuardo,
                "La inscripción debería guardarse"
        );

        Assert.assertTrue(
                emailSender.seEnvio,
                "El mail debería enviarse"
        );
    }
}