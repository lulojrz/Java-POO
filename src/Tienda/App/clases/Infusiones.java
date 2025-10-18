package Tienda.App.clases;


public  class Infusiones extends Producto {
    private Double pesoGramos;

    public Infusiones(Integer Id, String Nombre, double Precio, Integer Cantidad, double pesoGramos) {
        super(Id, Nombre, Precio, Cantidad);
        this.pesoGramos = pesoGramos;
    }
}

