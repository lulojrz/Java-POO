package Tienda.App;

import java.util.ArrayList;
import java.util.Scanner;
import Tienda.App.clases.*;
import Tienda.App.Excepciones.ProductoNoEncontradoException;


public class Main {
     public static  class Compra{
     private ArrayList<Producto> listaCompras;

        public Compra() {
            this.listaCompras = new ArrayList<>();
        }

        public double calcularCostoTotal() {
            double cont = 0.00;
            for (Producto p : listaCompras) {
                cont += p.Precio * p.Cantidad;
            }
            return cont;
        }

        public void mostrarProductos() {
            for (Producto p : listaCompras) {
                System.out.println(p.Nombre + ", cantidad: " + p.Cantidad + ", precio: " + p.Precio);
            }
        }

        public void agregarProducto(Producto p) {
            listaCompras.add(p);
        }
    }





    public static Producto buscarProductoporNombre(String busqueda, ArrayList<Producto> lista_productos)
            throws ProductoNoEncontradoException {

        for (Producto p : lista_productos) {
            if (p.Nombre.equalsIgnoreCase(busqueda)) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException("El producto '" + busqueda + "' no fue encontrado.");
    }

    public static void main(String[] args) {

        Boolean menu = true;
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> listaProductos = new ArrayList<>();
        ArrayList<Compra> pedidoCompra = new ArrayList<>();

        while (menu) {
            System.out.println("Ingrese una opción: " +
                    "1. Agregar Producto, " +
                    "2. Listar Productos, " +
                    "3. Buscar Producto, " +
                    "4. Eliminar Producto, " +
                    "5. Crear Pedido, " +
                    "6. Listar Pedido, " +
                    "7. Salir");

            String opcion = sc.nextLine();

            switch (Integer.parseInt(opcion)) {


                case 1:
                    System.out.println("Ingresar nombre: ");
                    String nombreProducto = sc.nextLine();
                    System.out.println("Ingresar precio: ");
                    String precioProducto = sc.nextLine();
                    Double precio_convertido = 0.00;
                    try {
                        precio_convertido = Double.parseDouble(precioProducto);
                        if (precio_convertido <0){
                            System.out.println("Debe ingresar un numero positivo");
                            break;
                        }
                    }
                    catch (NumberFormatException e){
                      System.out.println("Error debe ingresar un Numero");
                      break;
                    }
                    System.out.println("Ingresar cantidad: ");
                    String cantidadProducto = sc.nextLine();
                    Integer cantidad_ingresada_convertida =0;
                    try{
                        cantidad_ingresada_convertida = Integer.parseInt(cantidadProducto);
                        if( cantidad_ingresada_convertida <0){
                            System.out.println("Debe ingresar un numero Positivo");
                            break;
                        }
                    }catch(NumberFormatException e){
                        System.out.println("Error debe ingresar un numero entero positivo");
                        break;
                    }

                    System.out.println("Categoría: 1. Bebidas, 2. Infusiones, 3. Carnes");
                    String categoriaProducto = sc.nextLine();

                    switch (Integer.parseInt(categoriaProducto)) {
                        case 1:
                            System.out.println("Ingresar volumen (litros): ");
                            String volumen = sc.nextLine();
                            listaProductos.add(new Bebidas(
                                    listaProductos.size() + 1,
                                    nombreProducto,
                                    precio_convertido,
                                    cantidad_ingresada_convertida,
                                    Double.parseDouble(volumen)
                            ));
                            System.out.println("Producto agregado");
                            break;

                        case 2:
                            System.out.println("Ingresar peso en gramos: ");
                            String peso = sc.nextLine();
                            listaProductos.add(new Infusiones(
                                    listaProductos.size() + 1,
                                    nombreProducto,
                                    precio_convertido,
                                    cantidad_ingresada_convertida,
                                    Double.parseDouble(peso)
                            ));
                            System.out.println("Producto agregado");
                            break;

                        case 3:
                            System.out.println("Ingresar peso (gramos): ");
                            String peso_gramos = sc.nextLine();
                            System.out.println("Ingresar animal: ");
                            String animal = sc.nextLine();
                            listaProductos.add(new Carnes(
                                    listaProductos.size() + 1,
                                    nombreProducto,
                                    precio_convertido,
                                    cantidad_ingresada_convertida,
                                    Double.parseDouble(peso_gramos),
                                    animal
                            ));
                            System.out.println("Producto agregado");
                            break;

                        default:
                            System.out.println("Error, no existe esa categoria");
                            break;
                    }
                    break;


                case 2:
                    if (listaProductos.size()!=0) {
                        for (Producto p : listaProductos) {
                            System.out.println("Id: " + p.Id + ", Producto: " + p.Nombre +
                                    ", Precio: " + p.Precio + ", Cantidad: " + p.Cantidad);
                        }
                    } else {
                        System.out.println("No hay productos.");
                    }
                    break;


                case 3:
                    System.out.println("Ingrese nombre de producto para buscarlo: ");
                    String nombreBusqueda = sc.nextLine();
                    try {
                        Producto producto_encontrado = buscarProductoporNombre(nombreBusqueda, listaProductos);
                        System.out.println(producto_encontrado.Nombre + ", Cantidad: " + producto_encontrado.Cantidad + ", Precio: " + producto_encontrado.Precio);

                         System.out.println("¿que desea editar?");
                         String campo_seleccionado = sc.nextLine();
                         if ( campo_seleccionado.toLowerCase().equals("precio")) {
                             System.out.println("Ingrese nuevo precio");
                             String precio_nuevo = sc.nextLine();
                             Double precio_nuevo_convertido = Double.parseDouble(precio_nuevo);
                             if (precio_nuevo_convertido > 0) {
                               producto_encontrado.Precio = precio_nuevo_convertido;
                               System.out.println("Editado correctamente");
                                System.out.println( "Producto: "+ producto_encontrado.Nombre + ", Precio : " + producto_encontrado.Precio + ", Cantidad: "+ producto_encontrado.Cantidad);
                             }
                            else{
                                System.out.println("Error"); }
                             }
                         else if (campo_seleccionado.toLowerCase().equals("cantidad"))
                             {   System.out.println("ingrese nueva cantidad");
                                 String cantidad_nueva = sc.nextLine();
                                 Integer cantidad_convertida = Integer.parseInt(cantidad_nueva);
                               if (cantidad_convertida >0){
                                   producto_encontrado.Cantidad = cantidad_convertida;
                                   System.out.println("Editado correctamente");
                                   System.out.println( "Producto: "+ producto_encontrado.Nombre + ", Precio : " + producto_encontrado.Precio + ", Cantidad: "+ producto_encontrado.Cantidad); }
                                else{
                                    System.out.println("Error");
                                } }




                    } catch (ProductoNoEncontradoException e) {
                        System.out.println(e.getMessage());
                    } finally {
                        System.out.println("Búsqueda finalizada");
                    }
                    break;


                case 4:
                    System.out.println("Ingrese id del producto que desea eliminar: ");
                    String productoAEliminar = sc.nextLine();
                    Integer id = Integer.parseInt(productoAEliminar);
                    boolean encontrado = false;

                    for (Producto p : listaProductos) {
                        if (p.Id == id) {
                            listaProductos.remove(p);
                            encontrado = true;
                            System.out.println("Producto eliminado exitosamente");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Producto no encontrado");
                    }
                    break;


                case 5:
                    System.out.println("Para agregar un producto indique código y cantidad:");
                    for (Producto p : listaProductos) {
                        System.out.println("Id: " + p.Id + ", Producto: " + p.Nombre +
                                ", Precio: " + p.Precio + ", Cantidad: " + p.Cantidad);
                    }

                    System.out.println("Código: ");
                    String codigo_id = sc.nextLine();
                    System.out.println("Cantidad: ");
                    String cantidad_producto = sc.nextLine();
                    boolean existente = false;

                    for (Producto p : listaProductos) {
                        if (p.Id.equals(Integer.parseInt(codigo_id)) &&
                                (Integer.parseInt(cantidad_producto) <= p.Cantidad)) {

                            Compra miCompra = new Compra();
                            Producto pedido_ind = new Producto(
                                    p.Id, p.Nombre, p.Precio, Integer.parseInt(cantidad_producto)
                            );

                            miCompra.agregarProducto(pedido_ind);
                            pedidoCompra.add(miCompra);

                            p.Cantidad -= Integer.parseInt(cantidad_producto);
                            System.out.println("Agregado correctamente");
                            existente = true;
                            break;
                        }
                    }

                    if (!existente) {
                        System.out.println("Error: producto no encontrado o cantidad insuficiente");
                    }
                    break;


                case 6:
                    double contador = 0.00;
                    for (Compra c : pedidoCompra) {
                        c.mostrarProductos();
                        contador += c.calcularCostoTotal();
                    }
                    System.out.println("Total a pagar: $" + contador);
                    break;


                case 7:
                    System.out.println("Hasta pronto");
                    menu = false;
                    break;

                default:
                    System.out.println("Opción inválida");
                    break;
            }
        }
    }
}
