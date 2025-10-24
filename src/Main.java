import Model.ItemPedido;
import Model.Pedido;
import Model.Producto;
import Service.GeneralService;
import Service.PedidoService;
import Service.ProductoService;

import javax.crypto.spec.OAEPParameterSpec;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductoService productoService = new ProductoService();
        PedidoService pedidoService =new PedidoService();
        GeneralService gS = new GeneralService();
        boolean centinella = true;
        String menu =
                        "\n========================" +
                        "\n========================" +
                        "\nSistema de Gestion - TECH LAB"+
                        "\n========================" +
                        "\n========================"+
                        "\n1) Agregar Producto"+
                        "\n2) Listar Producto"+
                        "\n3) Buscar/Actualizar Producto"+
                        "\n4) Eliminar Producto"+
                        "\n5) Crear un Pedido"+
                        "\n6) Listar Pedido"+
                        "\n7) Salir"
                ;
        int opcion=0;

        while(centinella){
            System.out.println(menu);
            opcion = gS.ingresarEntero("Seleccione una opcion");
            if(opcion<1 || opcion>7){
                System.out.println("La opcion no es correcta");
            }else{
                switch (opcion){
                    case 1:
                        agregarProducto(productoService);
                        break;
                    case 2:
                        productoService.mostrarProductos();
                        break;
                    case 3:
                        buscarActualizar(productoService);
                        break;
                    case 4:
                        eliminarProducto(productoService);
                        break;
                    case 5:
                        crearPedido(pedidoService,productoService);
                        break;
                    case 6:
                        pedidoService.listarPedidos();
                        break;
                    case 7:
                        centinella=false;
                        System.out.println("Gracias por utilizar nuestro sistema");
                        break;


                }

            }





        }



    }



    private static void crearPedido(PedidoService pedidoService,ProductoService productoService) {
        Pedido pedido = new Pedido();
        GeneralService gS = new GeneralService();
        boolean centinela =true;
        while(centinela){
            System.out.println("Lista de productos por nombre y id: ");
            productoService.mostrarProductos();
            int id = gS.ingresarEntero("Ingrese el id del producto: ");
            Producto producto = productoService.buscarProducto(id);
            if(producto==null ){
                System.out.println("No existe el producto");
            } else if (producto.getCantidadStock()<=0) {
                System.out.println("No hay mas stock");
            } else if (producto.getCantidadStock()>0) {

                int cantidad;
                cantidad= gS.ingresarEntero("Ingrese la cantidad que va a comprar: ");
                while(cantidad> producto.getCantidadStock()) {
                    System.out.println("No hay cantidad suficiente");
                    cantidad = gS.ingresarEntero("Ingrese otra cantidad valida");
                }
                ItemPedido itemPedido = new ItemPedido(producto,cantidad,pedido.getIdPedido());
                pedido.setItemPedido(itemPedido);

                int opcionOtro= gS.ingresarEntero("Desea ingresar otro producto?\n1)Si\ncualquier tecla) NO");
                if(opcionOtro!=1){
                    pedidoService.crearPedido(pedido);
                    centinela=false;
                    System.out.println("Volviendo al menu...");
                }
            }


        }
    }

    private static void eliminarProducto(ProductoService productoService) {
        GeneralService gS = new GeneralService();
        Scanner scanner = new Scanner(System.in);
        int opcion = gS.ingresarEntero("Opciones de busqueda: " +
                "\n1) Por Nombre" +
                "\n2) Por Id");
        Producto producto;
        boolean centinela=true;
        while(centinela){
            switch (opcion){
                case 1:
                    System.out.println("Ingresar un nombre: ");
                    String nombre = scanner.nextLine();
                    producto=productoService.buscarProducto(nombre);
                    productoService.borrarPorId(producto.getId());
                    System.out.println("Eliminado con exito");
                    System.out.println("Presione enter..........");
                    centinela=false;
                    break;
                case 2:
                    int id= gS.ingresarEntero("Ingrese el id: ");
                    producto=productoService.buscarProducto(id);
                    productoService.borrarPorId(producto.getId());
                    System.out.println("Eliminado con exito");
                    System.out.println("Presione enter..........");
                    centinela=false;
                    break;
                default:
                    System.out.println("Ingrese una opcion valida");
                    break;

            }


        }
    }

    private static void buscarActualizar(ProductoService productoService) {
        GeneralService gS = new GeneralService();
        Scanner scanner = new Scanner(System.in);
        int opcion = gS.ingresarEntero("Opciones de busqueda: " +
                "\n1) Por Nombre" +
                "\n2) Por Id");
        Producto producto;
        boolean centinela=true;
        while(centinela){
            switch (opcion){
                case 1:
                    System.out.println("Ingresar un nombre: ");
                    String nombre = scanner.nextLine();
                    producto=productoService.buscarProducto(nombre);
                    actualizarProducto(productoService,producto);
                    centinela=false;
                    break;
                case 2:
                    int id= gS.ingresarEntero("Ingrese el id: ");
                    producto=productoService.buscarProducto(id);
                    actualizarProducto(productoService,producto);
                    centinela=false;
                    break;
                default:
                    System.out.println("Ingrese una opcion valida");
                    break;

            }


        }



    }

    public static void agregarProducto(ProductoService productoService){
        GeneralService gS = new GeneralService();

        Scanner sc=new Scanner(System.in);
        System.out.println("Ingrese el nombre del producto: ");
        String nombre =sc.nextLine();
        double precio = gS.ingresarNumeroDouble("Ingrese precio: ");
        int cantidadStock=gS.ingresarEntero("Ingresar cantidad de stock:");
        Producto producto = new Producto(nombre,precio,cantidadStock);
        productoService.agregarProductoBD(producto);

        System.out.println("Creado con Exito\n" + producto.toString());
        sc.nextLine();





    }
    public static void actualizarProducto(ProductoService productoService,Producto producto){
        Scanner scanner=new Scanner(System.in);
        GeneralService gS=new GeneralService();
        int opcionActualizar = gS.ingresarEntero("Desea Actualizar Datos: " +
                "\n1) SI" +
                "\ncualquiera ) NO");

        if(opcionActualizar==1){
            System.out.println("Nombre Actual : "+producto.getNombre()+"\nIngrese nuevo nombre: ");
            String nombreNuevo = scanner.nextLine();
            double precioNuevo= gS.ingresarNumeroDouble("Precio Actual: "+producto.getPrecio()+" \nIngrese nuevo precio ");
            int cantStockNueva = gS.ingresarEntero("Stock Actual: "+producto.getCantidadStock()+" \nIngrese el nuevo stock");
            productoService.actualizarProducto(producto,nombreNuevo,precioNuevo,cantStockNueva);
            System.out.println("Presione enter para volver al menu principal");
            scanner.nextLine();
        }else{
            System.out.println("Presione enter para volver al menu principal");
            scanner.nextLine();

        }


    }
    public static void listarProductos(ProductoService productoService){

    }
}