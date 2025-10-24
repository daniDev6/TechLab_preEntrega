package Service;

import DataBase.PedidoBD;
import Model.ItemPedido;
import Model.Pedido;

import java.util.ArrayList;

public class PedidoService {
    private PedidoBD pedidoBD = new PedidoBD();
    //Crear pedido
    public void crearPedido(Pedido pedido){
        pedidoBD.pedidos.add(pedido);
    }
    public void borrarPedidoId(int id){
        Pedido pedido= buscarPedidoId(id);
        if(pedido==null){
            System.out.println("No se encontro ningun pedido");
        }else{
            pedidoBD.pedidos.remove(pedido.getIdPedido()-1);
            System.out.println("Se borro con exito");
        }
    }
    public Pedido buscarPedidoId(int id){
        for(Pedido pedi : pedidoBD.pedidos){
            if(pedi.getIdPedido()==id){
                return pedi;
            }
        }
        return null;

    }
    public void listarPedidos(){
        System.out.println("Lista de todos los pedidos en la base de datos");
        for(Pedido pedi : pedidoBD.pedidos){
            System.out.println(pedi);
        }
    }
}
