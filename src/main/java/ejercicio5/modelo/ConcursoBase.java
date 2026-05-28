package ejercicio5.modelo;

import ejercicio5.service.InscripcionRepository;

public interface ConcursoBase {

    void inscribir(
            Participante participante,
            InscripcionRepository repo
    );
}