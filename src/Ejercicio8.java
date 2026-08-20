import javax.swing.*;
public class Ejercicio8 {
    public static int[] generarTablaMultiplicar(int numero) {
            int[] resultados = new int[10];
            for (int i = 0; i < resultados.length; i++) {
                resultados[i] = numero * (i + 1);
            }
            return resultados;
        }

        public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número para generar la tabla:"));
        int[] tabla = generarTablaMultiplicar(numero);
        String mensaje = "";
        for (int i = 0; i < tabla.length; i++) {
            mensaje += numero + " x " + (i + 1)
                        + " = " + tabla[i] + "\n";
            }

            JOptionPane.showMessageDialog(null, mensaje);
        }
    }

