package Escuela;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JComboBox;

public class Escuela {

    public Escuela() {

    }

    public void llenarCboDeCarreras(JComboBox<Carrera> cboCarrera) {
        cboCarrera.removeAllItems();
        String sql = "SELECT * FROM carreras";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrera c = new Carrera(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
                cboCarrera.addItem(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void llenarCboDeEstudiantes(JComboBox<Estudiante> cboEstudiante) {
        cboEstudiante.removeAllItems();
        String sql = "SELECT e.id, e.nombre, e.matricula, c.id AS id_carrera, c.nombre AS carrera "
                + "FROM estudiantes e INNER JOIN carreras c ON e.carrera = c.id";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrera carrera = new Carrera(
                        rs.getInt("id_carrera"),
                        rs.getString("carrera")
                );
                Estudiante est = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("matricula"),
                        carrera
                );
                cboEstudiante.addItem(est);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void llenarCboDeMaterias(JComboBox<Materia> cboMateria) {
        cboMateria.removeAllItems();
        String sql = "SELECT * FROM materias";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Materia m = new Materia(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
                cboMateria.addItem(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean insertarEstudiante(String nombre, String matricula, int carrera) {
        String sql = "INSERT INTO estudiantes (nombre, matricula, carrera) VALUES (?, ?, ?)";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, matricula);
            ps.setInt(3, carrera);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            System.out.println("Error     " + e.getMessage());
            return false;
        }
    }

    public boolean borrarEstudiante(int idEstudiante) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            System.out.println("Error     " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Estudiante> obtenerEstudiantes() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre, e.matricula, c.id AS idCarrera, c.nombre AS nombreCarrera "
                + "FROM estudiantes e INNER JOIN carreras c ON e.carrera = c.id";
        try (
                Connection con = Conectar.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrera carrera = new Carrera(
                        rs.getInt("idCarrera"),
                        rs.getString("nombreCarrera")
                );
                Estudiante est = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("matricula"),
                        carrera
                );
                lista.add(est);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Estudiante buscarAlEstudiante(int idEstudiante) {
        String sql = "SELECT e.id, e.nombre, e.matricula, c.id AS id_carrera, c.nombre AS carrera "
                + "FROM estudiantes e INNER JOIN carreras c ON e.carrera = c.id "
                + "WHERE e.id = ?";
        try (Connection con = Conectar.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Carrera carrera = new Carrera(
                        rs.getInt("id_carrera"),
                        rs.getString("carrera")
                );
                Estudiante est = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("matricula"),
                        carrera
                );
                return est;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean insertarMateria(String nombre) {
        String sql = "INSERT INTO materias (nombre) VALUES (?)";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setString(1, nombre);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean borrarMateria(int idMateria) {
        String sql = "DELETE FROM materias WHERE id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idMateria);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Materia> obtenerMaterias() {
        ArrayList<Materia> lista = new ArrayList<>();
        String sql = "SELECT * FROM materias";
        try (Connection con = Conectar.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Materia m = new Materia(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Materia buscarALaMateria(int idMateria) {
        String sql = "SELECT * FROM materias WHERE id = ?";
        try (Connection con = Conectar.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMateria);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Materia(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean insertarCalificacion(int idEstudiante, int idMateria, double calificacion) {
        String sql = "INSERT INTO calificaciones (estudiante, materia, calificacion) VALUES (?, ?, ?)";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idMateria);
            ps.setDouble(3, calificacion);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean borrarCalificacion(int idCalificacion) {
        String sql = "DELETE FROM calificaciones WHERE id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idCalificacion);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Calificacion> obtenerCalificaciones() {
        ArrayList<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT cal.id, cal.calificacion, " + "e.id AS id_est, e.nombre AS nombre_est, e.matricula, " + "m.id AS id_mat, m.nombre AS nombre_mat " + "FROM calificaciones cal " + "INNER JOIN estudiantes e ON cal.estudiante = e.id " + "INNER JOIN materias m ON cal.materia = m.id";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudiante estudiante = new Estudiante(
                        rs.getInt("id_est"),
                        rs.getString("nombre_est"),
                        rs.getString("matricula"),
                        null
                );
                Materia materia = new Materia(
                        rs.getInt("id_mat"),
                        rs.getString("nombre_mat")
                );
                Calificacion calificacion = new Calificacion(
                        rs.getInt("id"),
                        estudiante,
                        materia,
                        rs.getDouble("calificacion")
                );
                lista.add(calificacion);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Calificacion buscarALaCalificacion(int idCalificacion) {
        String sql = "SELECT cal.id, cal.calificacion, "
                + "e.id AS id_est, e.nombre AS nombre_est, e.matricula, "
                + "m.id AS id_mat, m.nombre AS nombre_mat "
                + "FROM calificaciones cal "
                + "INNER JOIN estudiantes e ON cal.estudiante = e.id "
                + "INNER JOIN materias m ON cal.materia = m.id "
                + "WHERE cal.id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idCalificacion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Estudiante estudiante = new Estudiante(
                        rs.getInt("id_est"),
                        rs.getString("nombre_est"),
                        rs.getString("matricula"),
                        null
                );
                Materia materia = new Materia(
                        rs.getInt("id_mat"),
                        rs.getString("nombre_mat")
                );
                Calificacion cal = new Calificacion(
                        rs.getInt("id"),
                        estudiante,
                        materia,
                        rs.getDouble("calificacion")
                );
                return cal;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public boolean insertarCarrera(String nombre) {
        String sql = "INSERT INTO carreras (nombre) VALUES (?)";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setString(1, nombre);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean borrarCarrera(int idCarrera) {
        String sql = "DELETE FROM carreras WHERE id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idCarrera);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<Carrera> obtenerCarreras() {
        ArrayList<Carrera> lista = new ArrayList<>();
        String sql = "SELECT * FROM carreras";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Carrera car = new Carrera(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
                lista.add(car);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Carrera buscarALaCarrera(int idCarrera) {
        String sql = "SELECT * FROM carreras WHERE id = ?";
        try (Connection conectar = Conectar.getConexion(); PreparedStatement ps = conectar.prepareStatement(sql)) {
            ps.setInt(1, idCarrera);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Carrera(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
}
