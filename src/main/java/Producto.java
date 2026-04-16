public class Producto {

    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String toFileFormat(){
        return nombre + "," + precio;
    }

    public static Producto fromFile(String linea){
        String[] partes = linea.split(",");
        return new Producto(partes[0], Double.parseDouble(partes[1]));
    }

    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}
