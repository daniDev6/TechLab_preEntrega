package DataBase;

import Model.Producto;

import java.util.ArrayList;

public class ProductosBD {
    public static ArrayList<Producto>  productos=new ArrayList<>();
    public ProductosBD(){
        productos.add(new Producto("Laptop Lenovo ThinkPad E14", 899.99, 15));
        productos.add(new Producto("Mouse Logitech M720 Triathlon", 49.99, 30));
        productos.add(new Producto("Teclado Mecánico Redragon Kumara", 59.99, 25));
        productos.add(new Producto("Monitor Samsung 27'' Curvo", 199.99, 10));
        productos.add(new Producto("Auriculares Sony WH-CH720N", 149.99, 20));
        productos.add(new Producto("Smartphone Samsung Galaxy S23", 999.99, 8));
        productos.add(new Producto("Tablet Lenovo Tab M10", 179.99, 12));
        productos.add(new Producto("Disco SSD Kingston 1TB", 89.99, 40));
        productos.add(new Producto("Memoria RAM Corsair 16GB DDR4", 69.99, 35));
        productos.add(new Producto("Fuente Corsair 650W 80+ Bronze", 79.99, 18));
        productos.add(new Producto("Placa de Video RTX 4070 12GB", 649.99, 5));
        productos.add(new Producto("Motherboard ASUS TUF B550M", 159.99, 10));
        productos.add(new Producto("Router TP-Link Archer AX23", 89.99, 22));
        productos.add(new Producto("Smartwatch Amazfit GTR 3", 179.99, 14));
        productos.add(new Producto("Parlante Bluetooth JBL Flip 6", 129.99, 20));
        productos.add(new Producto("Impresora HP DeskJet 2720e", 69.99, 16));
        productos.add(new Producto("Cámara Web Logitech C920 HD", 99.99, 12));
        productos.add(new Producto("Micrófono HyperX QuadCast", 139.99, 10));
        productos.add(new Producto("Cargador Portátil Anker 20.000mAh", 59.99, 25));
        productos.add(new Producto("Silla Gamer Cougar Armor One", 249.99, 6));


    }

}
