package org.example.Controlador;

import org.example.Modelo.Producto;
import org.example.Vista.ProductoView;

public class ProductoController {

    private Producto producto;
    private ProductoView vista;

    public ProductoController(Producto producto, ProductoView vista) {
        this.producto = producto;
        this.vista = vista;
    }


    public void mostrarProducto(){
        vista.mostrarProductos(producto);
    }

    public void mostrarValorInventario(){
        double valor = producto.calcularValorInventario();
        vista.mostrarValorInventario(valor);
    }

    public void actualizarCantidad(int nuevaCantidad){
        producto.setCantidad(nuevaCantidad);
        vista.mensaje("Cantidad Actualizada");


    }


}
