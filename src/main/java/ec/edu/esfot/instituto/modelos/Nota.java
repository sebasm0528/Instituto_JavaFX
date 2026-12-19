package ec.edu.esfot.instituto.modelos;

public class Nota {

    private int id;
    private int estudianteId;
    private int asignaturaId;
    private int profesorId;
    private double calificacion;
    private String nombreEstudiante;
    private String nombreAsignatura;

    public Nota(int id, int estudianteId, int asignaturaId, int profesorId, double calificacion, String nombreEstudiante, String nombreAsignatura) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.asignaturaId = asignaturaId;
        this.profesorId = profesorId;
        this.calificacion = calificacion;
        this.nombreEstudiante = nombreEstudiante;
        this.nombreAsignatura = nombreAsignatura;
    }

    public int getId() {
        return id;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public int getAsignaturaId() {
        return asignaturaId;
    }

    public int getProfesorId() {
        return profesorId;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public void setAsignaturaId(int asignaturaId) {
        this.asignaturaId = asignaturaId;
    }

    public void setProfesorId(int profesorId) {
        this.profesorId = profesorId;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }
}
