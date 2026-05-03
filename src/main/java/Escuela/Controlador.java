package Escuela;

import java.util.ArrayList;
import javax.swing.*;

public class Controlador {

    private Escuela modelo;
    private Interfaz vista;

    public Controlador(Escuela modelo, Interfaz vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void llenarCboCarrera(JComboBox<Carrera> cboCarreras) {
        modelo.llenarCboDeCarreras(cboCarreras);
    }

    public void llenarCboEstudiante(JComboBox<Estudiante> cboEstudiante) {
        modelo.llenarCboDeEstudiantes(cboEstudiante);
    }

    public void llenarCboMateria(JComboBox<Materia> cboMateria) {
        modelo.llenarCboDeMaterias(cboMateria);
    }

    public void agregarEstudiante(String nombre, String matricula, Carrera carrera) {
        boolean resultado = modelo.insertarEstudiante(nombre, matricula, carrera.getId());
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Estudiante agregado");
        } else {
            JOptionPane.showMessageDialog(null, "Error al agregar estudiante");
        }
    }

    public void eliminarEstudiante(int idEstudiante) {
        boolean resultado = modelo.borrarEstudiante(idEstudiante);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Estudiante eliminado");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo eliminar el estudiante");
        }
    }

    public ArrayList<Estudiante> listarEstudiantes() {
        return modelo.obtenerEstudiantes();
    }

    public void buscarEstudiante(int id) {
        Estudiante est = modelo.buscarAlEstudiante(id);
        if (est != null) {
            JOptionPane.showMessageDialog(null,
                    "ID                    " + est.getId()
                    + "\nNombre       " + est.getNombre()
                    + "\nMatrícula     " + est.getMatricula()
                    + "\nCarrera        " + est.getCarrera().getNombre()
            );
        } else {
            JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
        }
    }

    public void agregarMateria(String nombre) {
        boolean resultado = modelo.insertarMateria(nombre);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Materia agregada");
        } else {
            JOptionPane.showMessageDialog(null, "Error al agregar materia");
        }
    }

    public void eliminarMateria(int idMateria) {
        boolean resultado = modelo.borrarMateria(idMateria);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Materia eliminada");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo eliminar la materia");
        }
    }

    public ArrayList<Materia> listarMaterias() {
        return modelo.obtenerMaterias();
    }

    public void buscarMateria(int id) {
        Materia mat = modelo.buscarALaMateria(id);
        if (mat != null) {
            JOptionPane.showMessageDialog(null,
                    "ID                    " + mat.getId()
                    + "\nNombre       " + mat.getNombre()
            );
        } else {
            JOptionPane.showMessageDialog(null, "Materia no encontrada");
        }
    }

    public void agregarCalificacion(Estudiante estudiante, Materia materia, double calificacion) {
        boolean resultado = modelo.insertarCalificacion(estudiante.getId(), materia.getId(), calificacion);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Calificación agregada");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo asignar la calificación");
        }
    }

    public void eliminarCalificacion(int idCalificacion) {
        boolean resultado = modelo.borrarCalificacion(idCalificacion);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Calificación eliminada");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo eliminar la calificación");
        }
    }

    public ArrayList<Calificacion> listarCalificaciones() {
        return modelo.obtenerCalificaciones();
    }

    public void buscarCalificacion(int id) {
        Calificacion c = modelo.buscarALaCalificacion(id);
        if (c != null) {
            JOptionPane.showMessageDialog(null,
                    "ID                        " + c.getId()
                    + "\nEstudiante       " + c.getEstudiante().getNombre()
                    + "\nMateria            " + c.getMateria().getNombre()
                    + "\nCalificación      " + c.getCalificacion()
            );
        } else {
            JOptionPane.showMessageDialog(null, "Calificación no encontrada");
        }
    }

    public void agregarCarrera(String nombre) {
        boolean resultado = modelo.insertarCarrera(nombre);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Carrera agregada");
        } else {
            JOptionPane.showMessageDialog(null, "Error al agregar carrera");
        }
    }

    public void eliminarCarrera(int idCarrera) {
        boolean resultado = modelo.borrarCarrera(idCarrera);
        if (resultado) {
            JOptionPane.showMessageDialog(null, "Carrera eliminada");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo eliminar la carrera");
        }
    }

    public ArrayList<Carrera> listarCarreras() {
        return modelo.obtenerCarreras();
    }

    public void buscarCarrera(int id) {
        Carrera car = modelo.buscarALaCarrera(id);
        if (car != null) {
            JOptionPane.showMessageDialog(null,
                    "ID                    " + car.getId()
                    + "\nNombre       " + car.getNombre()
            );
        } else {
            JOptionPane.showMessageDialog(null, "Carrera no encontrada");
        }
    }
}
