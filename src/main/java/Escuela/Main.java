package Escuela;

public class Main {

    public static void main(String[] args) {
        Escuela modelo = new Escuela();
        Interfaz vista = new Interfaz();
        Controlador controlador = new Controlador(modelo, vista);
        vista.setControlador(controlador);
        vista.setVisible(true);
    }
}
