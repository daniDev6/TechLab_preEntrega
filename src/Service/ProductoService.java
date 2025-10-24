package Service;

import DataBase.ProductosBD;
import Model.Producto;

import java.util.ArrayList;

public class ProductoService {
    private ProductosBD productosBD=new ProductosBD();




    public Producto buscarProducto(int id){
        for(Producto pro : productosBD.productos){
                if(id==pro.getId()){
                    return pro;
                }
        }
        return null;
    }
    public Producto buscarProducto(String nombre){
        for(Producto pro : productosBD.productos){
                if(nombre.toUpperCase()==pro.getNombre().toUpperCase()){
                    return pro;
                }
        }
        return null;
    }
    //Le pongo boolean pensando a futuro para implementaciones a una base de datos
    public boolean agregarProductoBD(Producto producto){
        productosBD.productos.add(producto);
        return true;
    }
    public void mostrarProductos(){
        for(Producto prod : productosBD.productos){
            System.out.println(prod);
        }
    }
    public void mostrarProductoId(int id){
        var producto=buscarProducto(id);
        if(producto!=null){
            System.out.println(producto);
        }else{
            System.out.println("No se encontro ningun resultado");
        }

    }
    public void borrarPorId(int id){
        var producto = buscarProducto(id);
        if(producto==null){
            System.out.println("No se encontro ningun producto con ese id");
        }else{
            productosBD.productos.remove(id);
            System.out.println("Se elimino con exito");
        }
    }
    public void actualizarProducto(Producto producto,String nombre,double precio,int cantStock){
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setCantidadStock(cantStock);
    }
    public void actualizarProductoID(int id,String nombre,double precio,int cantStock){
        Producto producto = buscarProducto(id);
        if(producto!=null){
            actualizarProducto(producto,nombre,precio,cantStock);
        }
    }
    public void actualizarProductoNombre(String nombre,double precio,int cantStock){
        Producto producto = buscarProducto(nombre);
        if(producto!=null){
            actualizarProducto(producto,nombre,precio,cantStock);
        }
    }



}
