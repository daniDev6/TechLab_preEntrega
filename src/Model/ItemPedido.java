package Model;

public class ItemPedido {
    //Creo que para hacer el codigo mas liviano usare por ahora el id del producto nada mas
    private Producto producto;
    private int cantidad;
    private int idPedido;

    public ItemPedido(Producto producto, int cantidad, int idPedido) {
        this.cantidad = cantidad;
        this.idPedido = idPedido;
        producto.disminuirStock(cantidad);

        this.producto=producto;

    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public ItemPedido() {
    }

    @Override
    public String toString() {
        return "ItemPedido{" +
                "producto=" + producto +
                ", cantidad=" + cantidad +
                ", idPedido=" + idPedido +
                '}';
    }
}
