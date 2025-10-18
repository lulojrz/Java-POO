package Tienda.App.clases;



public  class Bebidas extends Producto {
    private Double volumenLitros;

    public Bebidas(Integer Id, String Nombre, double Precio, Integer Cantidad, double volumenLitros) {
        super(Id, Nombre, Precio, Cantidad);
        this.volumenLitros = volumenLitros;
    }
}