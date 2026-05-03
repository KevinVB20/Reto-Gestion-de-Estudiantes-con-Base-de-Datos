package Escuela;

public class Estudiante {

    private int id;
    private String nombre, matricula;
    private Carrera carrera;

    public Estudiante(int id, String nombre, String matricula, Carrera carrera) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
