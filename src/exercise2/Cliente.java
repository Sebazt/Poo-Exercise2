package exercise2;

public class Cliente extends Persona {

    private int cantidadAmarres;

    public Cliente(String nombre, String documento, int cantidadAmarres) {
        super(nombre, documento);
        this.cantidadAmarres = cantidadAmarres;
    }

    public int getCantidadAmarres() {
        return cantidadAmarres;
    }
}
