package Tienda.App.clases;



public  class Carnes extends Producto {
    private Double peso;
    private String animal;

    public Carnes(Integer Id, String Nombre, double Precio, Integer Cantidad, double peso, String animal) {
        super(Id, Nombre, Precio, Cantidad);
        this.peso = peso;
        this.animal = animal;
    }
}
