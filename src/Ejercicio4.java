import javax.swing.*;

public class Ejercicio4 {
    public static boolean esPar(int numero){
        return numero % 2 == 0 ;
    }
    public static void main(String[]arg){
        boolean resultado = esPar(78);
        JOptionPane.showMessageDialog(null, "¿es par? " + resultado);
    }
}
