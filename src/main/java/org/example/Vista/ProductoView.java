package org.example.Vista;

import org.example.Modelo.Producto;

public class ProductoView {


    public void mostrarProductos(Producto producto){

        System.out.println("---------- INFORMACION DEL PRODUCTO----------------");
        System.out.println("Codigo " + producto.getCodigo());
        System.out.println("Nombre " + producto.getNombre());
        System.out.println("Precio " + producto.getPrecio());
        System.out.println("Cantidad " + producto.getCantidad());

    }

    public void mostrarValorInventario(double valor){
        System.out.println("Valor total del inventario " + valor);
    }

    public void mensaje(String mensaje){
        System.out.println(mensaje);

    }




}
