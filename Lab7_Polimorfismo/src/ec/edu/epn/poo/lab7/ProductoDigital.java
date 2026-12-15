package ec.edu.epn.poo.lab7;

// Desafío 1 (exploratorio): una tarjeta de regalo digital
public class ProductoDigital extends Producto {
    private final String codigoCanje;

    public ProductoDigital(String nombre, double precio, String codigoCanje) {
        super(nombre, precio, 0);        // ¿qué stock tiene algo digital?
        this.codigoCanje = codigoCanje;
    }

    public String getCodigoCanje() {
        return codigoCanje;
    }
}
