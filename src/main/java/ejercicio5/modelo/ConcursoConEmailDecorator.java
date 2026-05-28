package ejercicio5.modelo;

import ejercicio5.service.InscripcionRepository;
import org.mailtrap.EmailSender;

public class ConcursoConEmailDecorator
        extends ConcursoDecorator {

    private EmailSender emailSender;

    public ConcursoConEmailDecorator(
            ConcursoBase concurso,
            EmailSender emailSender
    ) {

        super(concurso);
        this.emailSender = emailSender;
    }

    @Override
    public void inscribir(
            Participante participante,
            InscripcionRepository repo
    ) {

        // inscripción normal
        super.inscribir(
                participante,
                repo
        );

        // comportamiento agregado
        emailSender.sendEmail(
                participante.getMail(),
                "Inscripción confirmada",
                "Te inscribiste correctamente al concurso."
        );
    }
}