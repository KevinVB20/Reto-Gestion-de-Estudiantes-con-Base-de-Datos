package Escuela;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class Interfaz extends JFrame {

    private Controlador controlador;
    Font Fuente = new Font("Verdana", Font.BOLD, 20);
    JTabbedPane selector;
    JPanel contenedor, panelTitulo, panelSelector, tabCalificaciones, tabCarreras, tabEstudiantes, tabMaterias;
    JPanel tabCalificaciones1, tabCalificaciones2, tabCalificaciones3, tabCalificaciones4, tabCalificaciones5, tabCalificaciones6;
    JPanel tabCarreras1, tabCarreras2, tabCarreras3, tabCarreras4;
    JPanel tabEstudiantes1, tabEstudiantes2, tabEstudiantes3, tabEstudiantes4, tabEstudiantes5, tabEstudiantes6;
    JPanel tabMaterias1, tabMaterias2, tabMaterias3, tabMaterias4;
    JLabel titulo;
    JTextField txtIdCalificacion, txtCalificacion;
    JTextField txtIdCarrera, txtCarrera;
    JTextField txtIdEstudiante, txtEstudiante, txtMatricula;
    JTextField txtIdMateria, txtMateria;
    JComboBox<Carrera> cboCarrera;
    JComboBox<Estudiante> cboEstudiante;
    JComboBox<Materia> cboMateria;
    JButton btnACalificacion, btnECalificacion, btnLCalificacion, btnBCalificacion;
    JButton btnACarrera, btnECarrera, btnLCarrera, btnBCarrera;
    JButton btnAEstudiante, btnEEstudiante, btnLEstudiante, btnBEstudiante;
    JButton btnAMateria, btnEMateria, btnLMateria, btnBMateria;
    JTable tblCalificaciones, tblCarreras, tblEstudiantes, tblMaterias;
    DefaultTableModel modeloTblCalificaciones, modeloTblCarreras, modeloTblEstudiantes, modeloTblMaterias;
    JScrollPane scrollCalificaciones, scrollCarreras, scrollEstudiantes, scrollMaterias;
    String s = "                     ";

    public Interfaz() {
        setTitle("C O N T R O L     E S C O L A R");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        InicializarComponentes();
        titulo = etiqueta("C O N T R O L          E S C O L A R");
        titulo.setForeground(Color.RED);
        titulo.setFont(new Font("Forte", Font.BOLD, 30));
        panelTitulo.add(titulo);
        selector.setFont(Fuente);
        selector.setForeground(Color.BLUE);
        selector.addTab("CALIFICACIONES", tabCalificaciones);
        selector.addTab("CARRERAS", tabCarreras);
        selector.addTab("ESTUDIANTES", tabEstudiantes);
        selector.addTab("MATERIAS", tabMaterias);
        panelSelector.add(selector, BorderLayout.CENTER);
        contenedor.add(panelTitulo);
        contenedor.add(panelSelector);
        add(contenedor);
        //Pestaña Calificaciones
        tabCalificaciones1.add(etiqueta("Ingrese el identificador de la calificación              " + s + s));
        txtIdCalificacion = campoDeTexto(10);
        tabCalificaciones1.add(txtIdCalificacion);
        tabCalificaciones2.add(etiqueta("Seleccione el estudiante     " + s + s));
        cboEstudiante.setFont(Fuente);
        cboEstudiante.setForeground(new Color(0, 200, 71));
        tabCalificaciones2.add(cboEstudiante);
        tabCalificaciones3.add(etiqueta("Seleccione la materia          " + s + s));
        cboMateria.setFont(Fuente);
        cboMateria.setForeground(new Color(0, 200, 71));
        tabCalificaciones3.add(cboMateria);
        tabCalificaciones4.add(etiqueta("Ingrese la calificación que tiene el estudiante       "  + s + s));
        txtCalificacion = campoDeTexto(10);
        tabCalificaciones4.add(txtCalificacion);
        btnACalificacion = boton("AGREGAR");
        btnECalificacion = boton("ELIMINAR");
        btnLCalificacion = boton("LISTAR");
        btnBCalificacion = boton("BUSCAR");
        tabCalificaciones5.add(btnACalificacion);
        tabCalificaciones5.add(btnECalificacion);
        tabCalificaciones5.add(btnLCalificacion);
        tabCalificaciones5.add(btnBCalificacion);

        modeloTblCalificaciones.addColumn("I D");
        modeloTblCalificaciones.addColumn("E S T U D I A N T E");
        modeloTblCalificaciones.addColumn("M A T E R I A");
        modeloTblCalificaciones.addColumn("C A L I F I C A C I Ó N");
        tblCalificaciones = new JTable(modeloTblCalificaciones);
        configurarTabla(tblCalificaciones);
        scrollCalificaciones = new JScrollPane(tblCalificaciones);
        tabCalificaciones6.add(scrollCalificaciones, BorderLayout.CENTER);

        btnACalificacion.addActionListener(e -> {
            Estudiante estudiante = (Estudiante) cboEstudiante.getSelectedItem();
            Materia materia = (Materia) cboMateria.getSelectedItem();
            String texto = txtCalificacion.getText().trim();
            if (estudiante == null || materia == null || texto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Completa todos los campos");
                return;
            }
            try {
                double calificacion = Double.parseDouble(texto);
                if (calificacion < 0 || calificacion > 10) {
                    JOptionPane.showMessageDialog(null, "La calificación debe estar entre 0 y 10");
                    return;
                }
                controlador.agregarCalificacion(estudiante, materia, calificacion);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Calificación inválida");
            }
        });
        btnECalificacion.addActionListener(e -> {
            String texto = txtIdCalificacion.getText().trim();
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la calificación");
                return;
            }
            try {
                int idCalificacion = Integer.parseInt(texto);
                int opcion = JOptionPane.showConfirmDialog(null, "¿Eliminar calificación?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    controlador.eliminarCalificacion(idCalificacion);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });
        btnLCalificacion.addActionListener(e -> {
            modeloTblCalificaciones.setRowCount(0);
            ArrayList<Calificacion> lista = controlador.listarCalificaciones();
            for (Calificacion c : lista) {
                modeloTblCalificaciones.addRow(new Object[]{
                    c.getId(),
                    c.getEstudiante().getNombre(),
                    c.getMateria().getNombre(),
                    c.getCalificacion()
                });
            }
        });
        btnBCalificacion.addActionListener(e -> {
            String texto = txtIdCalificacion.getText().trim();
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la calificación");
                return;
            }
            try {
                int id = Integer.parseInt(texto);
                controlador.buscarCalificacion(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });
        //Pestaña Carreras
        tabCarreras1.add(etiqueta("Ingrese el identificador de la carrera" + s + s + s));
        txtIdCarrera = campoDeTexto(10);
        tabCarreras1.add(txtIdCarrera);
        tabCarreras2.add(etiqueta("Ingrese el nombre de la carrera     " + s));
        txtCarrera = campoDeTexto(25);
        tabCarreras2.add(txtCarrera);
        btnACarrera = boton("AGREGAR");
        btnECarrera = boton("ELIMINAR");
        btnLCarrera = boton("LISTAR");
        btnBCarrera = boton("BUSCAR");
        tabCarreras3.add(btnACarrera);
        tabCarreras3.add(btnECarrera);
        tabCarreras3.add(btnLCarrera);
        tabCarreras3.add(btnBCarrera);

        modeloTblCarreras.addColumn("I D");
        modeloTblCarreras.addColumn("N O M B R E");
        tblCarreras = new JTable(modeloTblCarreras);
        configurarTabla(tblCarreras);
        scrollCarreras = new JScrollPane(tblCarreras);
        tabCarreras4.add(scrollCarreras, BorderLayout.CENTER);
        
        btnACarrera.addActionListener(e -> {
            String nombre = txtCarrera.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el nombre de la carrera");
                return;
            }
            controlador.agregarCarrera(nombre);
            controlador.llenarCboCarrera(cboCarrera);
        });
        btnECarrera.addActionListener(e -> {
            String idTexto = txtIdCarrera.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la carrera");
                return;
            }
            try {
                int idCarrera = Integer.parseInt(idTexto);
                int opcion = JOptionPane.showConfirmDialog(
                        null, "¿Eliminar Carrera?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    controlador.eliminarCarrera(idCarrera);
                    controlador.llenarCboCarrera(cboCarrera);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });
        btnLCarrera.addActionListener(e -> {
            modeloTblCarreras.setRowCount(0);
            ArrayList<Carrera> lista = controlador.listarCarreras();
            for (Carrera car : lista) {
                modeloTblCarreras.addRow(new Object[]{
                    car.getId(),
                    car.getNombre()
                });
            }
        });
        btnBCarrera.addActionListener(e -> {
            String idTexto = txtIdCarrera.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la carrera");
                return;
            }
            try {
                int idCarrera = Integer.parseInt(idTexto);
                controlador.buscarCarrera(idCarrera);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });
        //Pestaña Estudiantes
        tabEstudiantes1.add(etiqueta("Ingrese el identificador del estudiante                  " + s + s));
        txtIdEstudiante = campoDeTexto(10);
        tabEstudiantes1.add(txtIdEstudiante);
        tabEstudiantes2.add(etiqueta("Ingrese el nombre del estudiante  " + s));
        txtEstudiante = campoDeTexto(25);
        tabEstudiantes2.add(txtEstudiante);
        tabEstudiantes3.add(etiqueta("Ingrese la matrícula del estudiante" + s));
        txtMatricula = campoDeTexto(25);
        tabEstudiantes3.add(txtMatricula);
        tabEstudiantes4.add(etiqueta("Seleccione una carrera" + s + s + s));
        cboCarrera.setFont(Fuente);
        cboCarrera.setForeground(new Color(0, 200, 71));
        tabEstudiantes4.add(cboCarrera);
        btnAEstudiante = boton("AGREGAR");
        btnEEstudiante = boton("ELIMINAR");
        btnLEstudiante = boton("LISTAR");
        btnBEstudiante = boton("BUSCAR");
        tabEstudiantes5.add(btnAEstudiante);
        tabEstudiantes5.add(btnEEstudiante);
        tabEstudiantes5.add(btnLEstudiante);
        tabEstudiantes5.add(btnBEstudiante);
        
        modeloTblEstudiantes.addColumn("I D");
        modeloTblEstudiantes.addColumn("N O M B R E");
        modeloTblEstudiantes.addColumn("M A T R Í C  U L A");
        modeloTblEstudiantes.addColumn("C A R R E R A");
        tblEstudiantes = new JTable(modeloTblEstudiantes);
        configurarTabla(tblEstudiantes);
        scrollEstudiantes = new JScrollPane(tblEstudiantes);
        tabEstudiantes6.add(scrollEstudiantes, BorderLayout.CENTER);

        btnAEstudiante.addActionListener(e -> {
            String nombre = txtEstudiante.getText().trim();
            String matricula = txtMatricula.getText().trim();
            Carrera carrera = (Carrera) cboCarrera.getSelectedItem();
            if (nombre.isEmpty() || matricula.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Completa todos los campos");
                return;
            }
            controlador.agregarEstudiante(nombre, matricula, carrera);
            controlador.llenarCboEstudiante(cboEstudiante);
        });
        btnEEstudiante.addActionListener(e -> {
            String idTexto = txtIdEstudiante.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador del estudiante");
                return;
            }
            try {
                int idEstudiante = Integer.parseInt(idTexto);
                int opcion = JOptionPane.showConfirmDialog(
                        null, "¿Eliminar Estudiante?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    controlador.eliminarEstudiante(idEstudiante);
                    controlador.llenarCboEstudiante(cboEstudiante);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });

        btnLEstudiante.addActionListener(e -> {
            modeloTblEstudiantes.setRowCount(0);
            ArrayList<Estudiante> lista = controlador.listarEstudiantes();
            for (Estudiante est : lista) {
                modeloTblEstudiantes.addRow(new Object[]{
                    est.getId(),
                    est.getNombre(),
                    est.getMatricula(),
                    est.getCarrera().getNombre()
                });
            }
        });

        btnBEstudiante.addActionListener(e -> {
            String idTexto = txtIdEstudiante.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador del estudiante");
                return;
            }
            try {
                int idEstudiante = Integer.parseInt(idTexto);
                controlador.buscarEstudiante(idEstudiante);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });

        tabMaterias1.add(etiqueta("Ingrese el identificador de la materia                    " + s + s));
        txtIdMateria = campoDeTexto(10);
        tabMaterias1.add(txtIdMateria);
        tabMaterias2.add(etiqueta("Ingrese el nombre de la materia    " + s));
        txtMateria = campoDeTexto(25);
        tabMaterias2.add(txtMateria);
        btnAMateria = boton("AGREGAR");
        btnEMateria = boton("ELIMINAR");
        btnLMateria = boton("LISTAR");
        btnBMateria = boton("BUSCAR");
        tabMaterias3.add(btnAMateria);
        tabMaterias3.add(btnEMateria);
        tabMaterias3.add(btnLMateria);
        tabMaterias3.add(btnBMateria);

        modeloTblMaterias.addColumn("I D");
        modeloTblMaterias.addColumn("N O M B R E");
        tblMaterias = new JTable(modeloTblMaterias);
        configurarTabla(tblMaterias);
        scrollMaterias = new JScrollPane(tblMaterias);
        tabMaterias4.add(scrollMaterias, BorderLayout.CENTER);

        btnAMateria.addActionListener(e -> {
            String nombre = txtMateria.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el nombre de la materia");
                return;
            }
            controlador.agregarMateria(nombre);
            controlador.llenarCboMateria(cboMateria);
        });
        btnEMateria.addActionListener(e -> {
            String idTexto = txtIdMateria.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la materia");
                return;
            }
            try {
                int idMateria = Integer.parseInt(idTexto);
                int opcion = JOptionPane.showConfirmDialog(
                        null, "¿Eliminar Materia?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (opcion == JOptionPane.YES_OPTION) {
                    controlador.eliminarMateria(idMateria);
                    controlador.llenarCboMateria(cboMateria);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });
        btnLMateria.addActionListener(e -> {
            modeloTblMaterias.setRowCount(0);
            ArrayList<Materia> lista = controlador.listarMaterias();
            for (Materia m : lista) {
                modeloTblMaterias.addRow(new Object[]{
                    m.getId(),
                    m.getNombre()
                });
            }
        });
        btnBMateria.addActionListener(e -> {
            String idTexto = txtIdMateria.getText().trim();
            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debes ingresar el identificador de la materia");
                return;
            }
            try {
                int idMateria = Integer.parseInt(idTexto);
                controlador.buscarMateria(idMateria);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El identificador debe ser numérico");
            }
        });

        tabCalificaciones.add(tabCalificaciones1);
        tabCalificaciones.add(tabCalificaciones2);
        tabCalificaciones.add(tabCalificaciones3);
        tabCalificaciones.add(tabCalificaciones4);
        tabCalificaciones.add(tabCalificaciones5);
        tabCalificaciones.add(tabCalificaciones6);
        tabCarreras.add(tabCarreras1);
        tabCarreras.add(tabCarreras2);
        tabCarreras.add(tabCarreras3);
        tabCarreras.add(tabCarreras4);
        tabEstudiantes.add(tabEstudiantes1);
        tabEstudiantes.add(tabEstudiantes2);
        tabEstudiantes.add(tabEstudiantes3);
        tabEstudiantes.add(tabEstudiantes4);
        tabEstudiantes.add(tabEstudiantes5);
        tabEstudiantes.add(tabEstudiantes6);
        tabMaterias.add(tabMaterias1);
        tabMaterias.add(tabMaterias2);
        tabMaterias.add(tabMaterias3);
        tabMaterias.add(tabMaterias4);
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
        this.controlador.llenarCboCarrera(cboCarrera);
        this.controlador.llenarCboEstudiante(cboEstudiante);
        this.controlador.llenarCboMateria(cboMateria);
    }

    public void InicializarComponentes() {
        selector = new JTabbedPane();
        contenedor = new JPanel();
        panelTitulo = new JPanel();
        panelSelector = new JPanel();
        tabEstudiantes = new JPanel();
        tabEstudiantes1 = new JPanel();
        tabEstudiantes2 = new JPanel();
        tabEstudiantes3 = new JPanel();
        tabEstudiantes4 = new JPanel();
        tabEstudiantes5 = new JPanel();
        tabEstudiantes6 = new JPanel();
        tabMaterias = new JPanel();
        tabMaterias1 = new JPanel();
        tabMaterias2 = new JPanel();
        tabMaterias3 = new JPanel();
        tabMaterias4 = new JPanel();
        tabCalificaciones = new JPanel();
        tabCalificaciones1 = new JPanel();
        tabCalificaciones2 = new JPanel();
        tabCalificaciones3 = new JPanel();
        tabCalificaciones4 = new JPanel();
        tabCalificaciones5 = new JPanel();
        tabCalificaciones6 = new JPanel();
        tabCarreras = new JPanel();
        tabCarreras1 = new JPanel();
        tabCarreras2 = new JPanel();
        tabCarreras3 = new JPanel();
        tabCarreras4 = new JPanel();
        cboEstudiante = new JComboBox<>();
        cboMateria = new JComboBox<>();
        cboCarrera = new JComboBox<>();
        modeloTblCalificaciones = new DefaultTableModel();
        modeloTblCarreras = new DefaultTableModel();
        modeloTblEstudiantes = new DefaultTableModel();
        modeloTblMaterias = new DefaultTableModel();
        AsignarLayouts();
    }

    public void AsignarLayouts() {
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        panelTitulo.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelSelector.setLayout(new BorderLayout());
        tabEstudiantes.setLayout(new BoxLayout(tabEstudiantes, BoxLayout.Y_AXIS));
        tabEstudiantes1.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabEstudiantes2.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabEstudiantes3.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabEstudiantes4.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabEstudiantes5.setLayout(new FlowLayout(FlowLayout.CENTER));
        tabEstudiantes6.setLayout(new BorderLayout());
        tabMaterias.setLayout(new BoxLayout(tabMaterias, BoxLayout.Y_AXIS));
        tabMaterias1.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabMaterias2.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabMaterias3.setLayout(new FlowLayout(FlowLayout.CENTER));
        tabMaterias4.setLayout(new BorderLayout());
        tabCalificaciones.setLayout(new BoxLayout(tabCalificaciones, BoxLayout.Y_AXIS));
        tabCalificaciones1.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCalificaciones2.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCalificaciones3.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCalificaciones4.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCalificaciones5.setLayout(new FlowLayout(FlowLayout.CENTER));
        tabCalificaciones6.setLayout(new BorderLayout());
        tabCarreras.setLayout(new BoxLayout(tabCarreras, BoxLayout.Y_AXIS));
        tabCarreras1.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCarreras2.setLayout(new FlowLayout(FlowLayout.LEFT));
        tabCarreras3.setLayout(new FlowLayout(FlowLayout.CENTER));
        tabCarreras4.setLayout(new BorderLayout());
    }

    public JLabel etiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(Color.BLACK);
        etiqueta.setFont(Fuente);
        return etiqueta;
    }

    public JTextField campoDeTexto(int columnas) {
        JTextField campoDeTexto = new JTextField(columnas);
        campoDeTexto.setFont(Fuente);
        campoDeTexto.setForeground(new Color(0, 200, 71));
        campoDeTexto.setHorizontalAlignment(JTextField.CENTER);
        return campoDeTexto;
    }

    public JButton boton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(Fuente);
        boton.setBackground(Color.GREEN);
        return boton;
    }
    
    public void configurarTabla(JTable tabla){
        tabla.getTableHeader().setFont(new Font("Forte", Font.BOLD, 20));
        tabla.getTableHeader().setBackground(Color.CYAN);
        tabla.getTableHeader().setForeground(Color.BLUE);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 30));
        tabla.setRowHeight(25);
        tabla.setFont(Fuente);
    }
}
