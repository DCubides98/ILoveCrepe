public class Plato {

    private String nombre;
    private String categoria;
    private int precio;

    public Plato(String nombre, String categoria, int precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " (" + categoria + ") - $" + precio;
    }
}
