import java.util.ArrayList;

public class Restaurante {

    private String direccion;
    private ArrayList<Plato> menu = new ArrayList<>();
    private ArrayList<Mesa> mesas = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private int ultimoNumeroReserva = 0;

    public Restaurante() {
        direccion = "Av. Principal #123-45, Local 1 (dirección de ejemplo)";

        for (int i = 1; i <= 5; i++) {
            mesas.add(new Mesa(i));
        }

        menu.add(new Plato("Crepe de nutella", "Crepes dulces", 9000));
        menu.add(new Plato("Crepe de jamón y queso", "Crepes salados", 12000));
        menu.add(new Plato("Waffle con fresas y crema", "Waffles", 13000));
        menu.add(new Plato("Waffle de chocolate", "Waffles", 11000));
        menu.add(new Plato("Limonada natural", "Bebidas", 5000));
        menu.add(new Plato("Café americano", "Bebidas", 4500));
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Plato> getMenu() {
        return menu;
    }

    public Mesa buscarMesaLibre() {
        for (Mesa mesa : mesas) {
            if (mesa.isDisponible()) {
                return mesa;
            }
        }
        return null;
    }

    public Reserva crearReserva(String nombre, String telefono, String correo,
                                String fecha, String hora, int personas, Mesa mesa) {
        ultimoNumeroReserva++;
        mesa.setDisponible(false);
        Reserva reserva = new Reserva(ultimoNumeroReserva, nombre, telefono, correo,
                                      fecha, hora, personas, mesa);
        reservas.add(reserva);
        return reserva;
    }

    public Reserva buscarReserva(int numero) {
        for (Reserva reserva : reservas) {
            if (reserva.getNumero() == numero) {
                return reserva;
            }
        }
        return null;
    }

    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        if (menu.isEmpty()) {
            System.out.println("El menú está vacío.");
            return;
        }
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i));
        }
    }

    public void mostrarMesas() {
        System.out.println("\n--- MESAS ---");
        for (Mesa mesa : mesas) {
            System.out.println(mesa);
        }
    }

    public void mostrarReservas() {
        System.out.println("\n--- RESERVAS ---");
        if (reservas.isEmpty()) {
            System.out.println("Todavía no hay reservas.");
            return;
        }
        for (Reserva reserva : reservas) {
            System.out.println(reserva);
        }
    }
}
