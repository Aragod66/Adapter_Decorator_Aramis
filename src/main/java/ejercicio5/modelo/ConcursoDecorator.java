package ejercicio5.modelo;

import ejercicio5.service.InscripcionRepository;

public abstract class ConcursoDecorator
        implements ConcursoBase {

    protected ConcursoBase concurso;

    public ConcursoDecorator(
            ConcursoBase concurso
    ) {

        this.concurso = concurso;
    }

    @Override
    public void inscribir(
            Participante participante,
            InscripcionRepository repo
    ) {

        concurso.inscribir(
                participante,
                repo
        );
    }
}