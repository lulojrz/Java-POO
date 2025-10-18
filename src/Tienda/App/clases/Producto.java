package Tienda.App.clases;

public  class Producto {
    public  Integer Id;
    public String Nombre;
    public Double Precio;
    public Integer Cantidad;

    public Producto(Integer Id, String Nombre, Double Precio, Integer Cantidad) {
        this.Id = Id;
        this.Nombre = Nombre;
        this.Precio = Precio;
        this.Cantidad = Cantidad;
    }
}
