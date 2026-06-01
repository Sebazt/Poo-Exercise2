package exercise3;

public class Cliente extends Persona {

    private String representante;

    public Cliente(String nombres, String apellidos, int edad, String representante) {
        super(nombres, apellidos, edad);
        this.representante = representante;
    }

    public String getRepresentante() {
        return representante;
    }
}
