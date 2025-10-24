package Model;

import java.util.ArrayList;

public class Pedido {
    private static int codigoPedido=1;
    private static int idPedido;
    private ArrayList<ItemPedido> itemPedidos;

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public ArrayList<ItemPedido> getItemPedidos() {
        return itemPedidos;
    }

    public void setItemPedidos(ArrayList<ItemPedido> itemPedidos) {
        for(ItemPedido item : itemPedidos){
            item.setIdPedido(idPedido);
        }
        this.itemPedidos = itemPedidos;
    }

    public Pedido() {
        itemPedidos=new ArrayList<ItemPedido>();
        idPedido=codigoPedido;
        codigoPedido++;
    }
    public void setItemPedido(ItemPedido itemPedido){
        itemPedido.setIdPedido(idPedido);
        itemPedidos.add(itemPedido);
    }
    public Pedido(ArrayList<ItemPedido> itemPedidos) {
        this.idPedido=codigoPedido;
        this.itemPedidos = itemPedidos;
        codigoPedido++;
    }
    public double total(){
        double total=0;
        for(ItemPedido item : itemPedidos){
            total+=item.getProducto().getPrecio()*item.getCantidad();
        }
        return total;
    }
    @Override
    public String toString() {
        return "Pedido{" +
                "\nidPedido= " + idPedido+
                "\ncantidad productos= " + itemPedidos.size()+
                "\nTotal= " + total()+
                "\nitemPedidos=" + itemPedidos +
                '}';
    }
}
