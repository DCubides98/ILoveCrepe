public class Administrador {

    private Restaurante restaurante;

    public Administrador(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public void agregarPlato(String nombre, String categoria, int precio) {
        restaurante.getMenu().add(new Plato(nombre, categoria, precio));
    }

    public void cambiarPrecio(int posicion, int nuevoPrecio) {
        restaurante.getMenu().get(posicion).setPrecio(nuevoPrecio);
    }

    public void eliminarPlato(int posicion) {
        restaurante.getMenu().remove(posicion);
    }

    public void verReservas() {
        restaurante.mostrarReservas();
    }
}
