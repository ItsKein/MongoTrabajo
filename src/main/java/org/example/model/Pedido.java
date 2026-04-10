package org.example.model;

public class Pedido {

    private String producto;
    private double precio;

    public Pedido() {}

    public Pedido(String producto, double precio) {
        this.producto = producto;
        this.precio = precio;
    }

    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    @Override
    public String toString() {
        return "Pedido{producto='" + producto + "', precio=" + precio + "€}";
    }
}
