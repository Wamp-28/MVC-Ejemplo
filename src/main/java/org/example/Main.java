package org.example;

import org.example.Controlador.ProductoController;
import org.example.Modelo.Producto;
import org.example.Vista.ProductoView;

public class Main {
    public static void main(String[] args) {

        Producto producto = new Producto("P001", "TECLADO", 85000, 6);

        ProductoView vista = new ProductoView();

        ProductoController controlador = new ProductoController(producto, vista);

        controlador.mostrarProducto();
        controlador.mostrarValorInventario();

        controlador.actualizarCantidad(25);

        controlador.mostrarProducto();
        controlador.mostrarValorInventario();





    }
}