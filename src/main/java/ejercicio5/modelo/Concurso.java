package ejercicio5.modelo;

import ejercicio5.service.InscripcionRepository;

import java.time.LocalDate;

public class Concurso implements ConcursoBase {

    private int idConcurso;
    private LocalDate fechaApertura;
    private LocalDate fechaClausura;

    public static final String FUERA_DE_FECHA =
            "Inscripción fuera de fecha";

    public static final String YA_INSCRIPTO =
            "El participante ya está inscripto";

    public static final String FIN_ANTES_DE_INICIO =
            "La fecha de clausura no puede ser anterior a la de apertura";

    // Constructor nuevo
    public Concurso(
            LocalDate fechaApertura,
            LocalDate fechaClausura
    ) {

        if (fechaClausura.isBefore(fechaApertura)) {
            throw new IllegalArgumentException(
                    FIN_ANTES_DE_INICIO
            );
        }

        this.fechaApertura = fechaApertura;
        this.fechaClausura = fechaClausura;
    }

    // Constructor desde BD
    public Concurso(
            int id,
            LocalDate apertura,
            LocalDate clausura
    ) {

        this.idConcurso = id;
        this.fechaApertura = apertura;
        this.fechaClausura = clausura;
    }

    @Override
    public void inscribir(
            Participante participante,
            InscripcionRepository repo
    ) {

        if (participante.getIdParticipante() == 0) {
            throw new IllegalStateException(
                    "El participante debe guardarse antes"
            );
        }

        LocalDate hoy = LocalDate.now();

        if (!estaDentroDeRango(hoy)) {
            throw new IllegalStateException(
                    FUERA_DE_FECHA
            );
        }

        if (repo.existeInscripcion(
                this.idConcurso,
                participante.getIdParticipante()
        )) {

            throw new IllegalStateException(
                    YA_INSCRIPTO
            );
        }

        // Guardar inscripción
        repo.inscribir(
                this.idConcurso,
                participante.getIdParticipante(),
                hoy
        );

        // Bonus por primer día
        if (hoy.isEqual(fechaApertura)) {
            participante.sumarPuntos(10);
        }
    }

    private boolean estaDentroDeRango(
            LocalDate fecha
    ) {

        return (fecha.isEqual(fechaApertura)
                || fecha.isAfter(fechaApertura))
                &&
                (fecha.isEqual(fechaClausura)
                        || fecha.isBefore(fechaClausura));
    }

    public int getIdConcurso() {
        return idConcurso;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public LocalDate getFechaClausura() {
        return fechaClausura;
    }

    public void setIdConcurso(int id) {
        this.idConcurso = id;
    }
}