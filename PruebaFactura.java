package ejefactura.Interfaz;

import ejefactura.Factura.Factura;

public class PruebaFactura {
    public static void main(String[] args) {
        Factura f1 = new Factura("A123","Martillo", 3, 5.5);
        Factura f2 = new Factura("B456","Clavos", -2, 0);

        System.out.println("Factura 1:");
        System.out.println("Pieza: " + f1.getNumeroPieza());
        System.out.println("Descripcion: " + f1.getDescripcion());
        System.out.println("Cantidad: " + f1.getCantidad());
        System.out.println("Precio: " + f1.getPrecio());
        System.out.println("Total: " + f1.obtenerMontoFactura());

        System.out.println("Factura 2:");
        System.out.println("Pieza: " + f2.getNumeroPieza());
        System.out.println("Descripcion: " + f2.getDescripcion());
        System.out.println("Cantidad: " + f2.getCantidad());
        System.out.println("Precio: " + f2.getPrecio());
        System.out.println("Total: " + f2.obtenerMontoFactura());
    }
}
