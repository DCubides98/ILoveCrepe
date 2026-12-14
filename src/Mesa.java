public class Mesa {

    private int numero;
    private boolean disponible;

    public Mesa(int numero) {
        this.numero = numero;
        this.disponible = true;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Mesa " + numero + (disponible ? " - Disponible" : " - Ocupada");
    }
}
