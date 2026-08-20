import javax.swing.*;
import java.util.ArrayList;
class Producto {

    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class Ejercicio10 {
    public static void agregarProducto(
            ArrayList<Producto> productos,
            String nombre,
            double precio,
            int cantidad) {

        Producto producto = new Producto(nombre, precio, cantidad);

        productos.add(producto);
    }

    public static double calcularValorTotalInventario(
            ArrayList<Producto> productos) {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            total += producto.precio * producto.cantidad;
        }

        return total;
    }

    public static void mostrarInventario(
            ArrayList<Producto> productos) {
        String mensaje = "===== INVENTARIO =====\n\n";
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            mensaje += "Producto: " + producto.nombre
                    + "\nPrecio: $" + producto.precio
                    + "\nCantidad: " + producto.cantidad
                    + "\n\n";
        }

        JOptionPane.showMessageDialog(null, mensaje);
    }

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        int cantidadProductos = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos productos desea ingresar?"));

        for (int i = 0; i < cantidadProductos; i++) {

            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio:"));
            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad:"));

            agregarProducto(productos, nombre, precio, cantidad);
        }

        mostrarInventario(productos);

        double total = calcularValorTotalInventario(productos);
        JOptionPane.showMessageDialog(null, "El valor total del inventario es: $" + total);
    }
}
