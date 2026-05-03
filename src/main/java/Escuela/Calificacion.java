package Escuela;

public class Calificacion {

    private int id;
    private Estudiante estudiante;
    private Materia materia;
    private double calificacion;

    public Calificacion(int id, Estudiante estudiante, Materia materia, double calificacion) {
        this.id = id;
        this.estudiante = estudiante;
        this.materia = materia;
        this.calificacion = calificacion;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Materia getMateria() {
        return materia;
    }

    public double getCalificacion() {
        return calificacion;
    }

}
