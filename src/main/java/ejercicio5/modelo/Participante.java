package ejercicio5.modelo;

import ejercicio5.db.ParticipanteDAO;
import ejercicio5.service.InscripcionRepository;

public class Participante {

    private int idParticipante;
    private String nombre;
    private int puntos;
    private String mail;

    // Constructor nuevo
    public Participante(
            String nombre,
            String mail
    ) {

        this.nombre = nombre;
        this.mail = mail;
        this.puntos = 0;
    }

    // Constructor desde BD
    public Participante(
            int id,
            String nombre,
            int puntos,
            String mail
    ) {

        this.idParticipante = id;
        this.nombre = nombre;
        this.mail = mail;
        this.puntos = puntos;
    }

    // Guardar
    public void guardar() {
        new ParticipanteDAO().guardar(this);
    }

    // Inscripción (adaptada al Decorator)
    public void inscribirse(
            ConcursoBase concurso,
            InscripcionRepository repo
    ) {

        concurso.inscribir(
                this,
                repo
        );
    }

    public void sumarPuntos(
            int cantidad
    ) {

        this.puntos += cantidad;

        // persistir cambio
        new ParticipanteDAO()
                .actualizarPuntos(this);
    }

    // Getters
    public int getIdParticipante() {
        return idParticipante;
    }

    public String getNombre() {
        return nombre;
    }

    public int consultarPuntos() {
        return puntos;
    }

    public String getMail() {
        return mail;
    }

    // Setter para DAO
    public void setIdParticipante(
            int id
    ) {

        this.idParticipante = id;
    }
}