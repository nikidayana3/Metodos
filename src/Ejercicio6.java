
import javax.swing.*;
public class Ejercicio6 {
        double nota;
        public Ejercicio6(double nota) {
            this.nota = nota;
        }

        public void mostrarBoletin() {
            JOptionPane.showMessageDialog(null, "La nota del estudiante es: " + this.nota);
        }
        public static double compararNotas(double n1, double n2) {
            if (n1 > n2) {
                return n1;
            } else {
                return n2;
            }
        }
        public static void main(String[] args) {
            double nota = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota del estudiante:"));
            Ejercicio6 estudiante = new Ejercicio6(nota);
            estudiante.mostrarBoletin();
            double n1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la primera nota:"));
            double n2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la segunda nota:"));
            double mayor = compararNotas(n1, n2);

            JOptionPane.showMessageDialog(null, "La nota mayor es: " + mayor);
        }
    }

