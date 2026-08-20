
import javax.swing.*;
public class Ejercicio5 {
    public static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
        }
        public static double calcularPromedio(double[] notas) {
            double suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma += notas[i];
            }

            return suma / notas.length;
        }

        public static void main(String[] args) {
            double nota1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la primera nota:"));
            double nota2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la segunda nota:"));
            double promedio1 = calcularPromedio(nota1, nota2);

            JOptionPane.showMessageDialog(null, "Promedio de las dos notas: " + promedio1);

            double[] notas = {nota1, nota2, 4.5, 5.0};

            double promedio2 = calcularPromedio(notas);

            JOptionPane.showMessageDialog(null, "Promedio de todas las notas: " + promedio2);
        }
    }

