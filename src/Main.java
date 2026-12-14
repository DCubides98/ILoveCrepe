import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Restaurante restaurante = new Restaurante();
        Administrador administrador = new Administrador(restaurante);

        System.out.println("¡Bienvenido a I Love Crepe!");

        while (true) {
            System.out.println("\n=== ¿QUIÉN ESTÁ OPERANDO? ===");
            System.out.println("1. Cliente");
            System.out.println("2. Recepcionista");
            System.out.println("3. Administrador");
            System.out.println("0. Salir");
            int usuario = leerEntero("Opción: ");

            if (usuario == 0) {
                break;
            }

            switch (usuario) {
                case 1:
                    menuCliente(restaurante);
                    break;
                case 2:
                    menuRecepcionista(restaurante);
                    break;
                case 3:
                    menuAdministrador(restaurante, administrador);
                    break;
                default:
                    System.out.println("Opción no válida.");
                    continue;
            }
            System.out.println("\n1. Volver a escoger usuario");
            System.out.println("2. Salir del programa");
            if (leerEntero("Opción: ") != 1) {
                break;
            }
        }

        System.out.println("¡Gracias por visitar I Love Crepe!");
        sc.close();
    }

    // ---------- CLIENTE ----------

    private static void menuCliente(Restaurante restaurante) {
        System.out.println("\n--- CLIENTE ---");
        System.out.println("1. Consultar menú");
        System.out.println("2. Consultar dirección del local");
        System.out.println("3. Reservar una mesa");
        System.out.println("4. Consultar o cancelar una reserva");
        int opcion = leerEntero("Opción: ");

        switch (opcion) {
            case 1:
                restaurante.mostrarMenu();
                break;
            case 2:
                System.out.println("Dirección: " + restaurante.getDireccion());
                break;
            case 3:
                reservarMesa(restaurante);
                break;
            case 4:
                consultarOCancelarReserva(restaurante);
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void reservarMesa(Restaurante restaurante) {
        Mesa mesa = restaurante.buscarMesaLibre();
        if (mesa == null) {
            System.out.println("Lo sentimos, no hay mesas disponibles en este momento.");
            return;
        }

        System.out.println("\n--- NUEVA RESERVA ---");
        String nombre = leerTexto("Nombre completo: ");
        String telefono = leerTexto("Teléfono: ");
        String correo = leerTexto("Correo: ");
        String fecha = leerTexto("Fecha (dd/mm/aaaa): ");
        String hora = leerTexto("Hora (hh:mm): ");
        int personas = leerEntero("Número de personas: ");

        Reserva reserva = restaurante.crearReserva(nombre, telefono, correo, fecha, hora, personas, mesa);

        System.out.println("\nSu reserva quedó registrada con la mesa " + mesa.getNumero() + ":");
        System.out.println(reserva);
        System.out.println("\n¿Qué desea hacer?");
        System.out.println("1. Confirmar reserva");
        System.out.println("2. Cancelar reserva");

        int decision;
        do {
            decision = leerEntero("Opción: ");
        } while (decision != 1 && decision != 2);

        if (decision == 1) {
            System.out.println("¡Reserva confirmada! Guarde su número de reserva: " + reserva.getNumero());
        } else {
            reserva.cancelar();
            System.out.println("Reserva cancelada. La mesa quedó libre.");
        }
    }

    private static void consultarOCancelarReserva(Restaurante restaurante) {
        int numero = leerEntero("Número de reserva: ");
        Reserva reserva = restaurante.buscarReserva(numero);

        if (reserva == null) {
            System.out.println("No se encontró ninguna reserva con ese número.");
            return;
        }

        System.out.println(reserva);
        if (reserva.getEstado().equals("cancelada")) {
            System.out.println("Esta reserva ya está cancelada.");
            return;
        }

        String respuesta = leerTexto("¿Desea cancelarla? (s/n): ");
        if (respuesta.equalsIgnoreCase("s")) {
            reserva.cancelar();
            System.out.println("Reserva cancelada. La mesa quedó libre.");
        }
    }

    // ---------- RECEPCIONISTA ----------

    private static void menuRecepcionista(Restaurante restaurante) {
        System.out.println("\n--- RECEPCIONISTA ---");
        System.out.println("1. Ver reservas y su estado");
        System.out.println("2. Ver disponibilidad de mesas");
        int opcion = leerEntero("Opción: ");

        switch (opcion) {
            case 1:
                restaurante.mostrarReservas();
                break;
            case 2:
                restaurante.mostrarMesas();
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    // ---------- ADMINISTRADOR ----------

    private static void menuAdministrador(Restaurante restaurante, Administrador administrador) {
        System.out.println("\n--- ADMINISTRADOR ---");
        System.out.println("1. Ver menú");
        System.out.println("2. Agregar plato");
        System.out.println("3. Cambiar precio de un plato");
        System.out.println("4. Quitar plato");
        System.out.println("5. Ver todas las reservas");
        int opcion = leerEntero("Opción: ");

        switch (opcion) {
            case 1:
                restaurante.mostrarMenu();
                break;
            case 2:
                agregarPlato(administrador);
                break;
            case 3:
                cambiarPrecio(restaurante, administrador);
                break;
            case 4:
                quitarPlato(restaurante, administrador);
                break;
            case 5:
                administrador.verReservas();
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void agregarPlato(Administrador administrador) {
        System.out.println("\n--- AGREGAR PLATO ---");
        String nombre = leerTexto("Nombre del plato: ");
        String categoria = leerTexto("Categoría (ej: Crepes, Waffles, Bebidas): ");
        int precio = leerEntero("Precio: ");
        administrador.agregarPlato(nombre, categoria, precio);
        System.out.println("Plato agregado al menú.");
    }

    private static void cambiarPrecio(Restaurante restaurante, Administrador administrador) {
        int indice = elegirPlato(restaurante);
        if (indice == -1) {
            return;
        }
        int nuevoPrecio = leerEntero("Nuevo precio: ");
        administrador.cambiarPrecio(indice, nuevoPrecio);
        System.out.println("Precio actualizado.");
    }

    private static void quitarPlato(Restaurante restaurante, Administrador administrador) {
        int indice = elegirPlato(restaurante);
        if (indice == -1) {
            return;
        }
        administrador.eliminarPlato(indice);
        System.out.println("Plato quitado del menú.");
    }

    private static int elegirPlato(Restaurante restaurante) {
        restaurante.mostrarMenu();
        if (restaurante.getMenu().isEmpty()) {
            return -1;
        }
        int numero = leerEntero("Número del plato: ");
        if (numero < 1 || numero > restaurante.getMenu().size()) {
            System.out.println("Número no válido.");
            return -1;
        }
        return numero - 1;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor escriba una opción válida.");
            }
        }
    }
    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo no puede estar vacío.");
        }
    }
}
