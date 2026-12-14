public class Reserva {

    private int numero;
    private String nombreCliente;
    private String telefono;
    private String correo;
    private String fecha;
    private String hora;
    private int numeroPersonas;
    private Mesa mesa;
    private String estado; // "confirmada" o "cancelada"

    public Reserva(int numero, String nombreCliente, String telefono, String correo,
                   String fecha, String hora, int numeroPersonas, Mesa mesa) {
        this.numero = numero;
        this.nombreCliente = nombreCliente;
        this.telefono = telefono;
        this.correo = correo;
        this.fecha = fecha;
        this.hora = hora;
        this.numeroPersonas = numeroPersonas;
        this.mesa = mesa;
        this.estado = "confirmada";
    }

    public int getNumero() {
        return numero;
    }

    public String getEstado() {
        return estado;
    }

    // Cancela la reserva y libera la mesa
    public void cancelar() {
        if (estado.equals("cancelada")) {
            return; // ya estaba cancelada: no liberamos la mesa otra vez
        }
        estado = "cancelada";
        mesa.setDisponible(true);
    }

    @Override
    public String toString() {
        return "Reserva #" + numero + "\n"
             + "  Cliente: " + nombreCliente + " | Tel: " + telefono + " | Correo: " + correo + "\n"
             + "  Fecha: " + fecha + " " + hora + " | Personas: " + numeroPersonas + "\n"
             + "  Mesa: " + mesa.getNumero() + " | Estado: " + estado;
    }
}
