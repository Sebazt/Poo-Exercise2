package exercise3;

public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(Cliente cliente, double saldo) {
        super(cliente, saldo);
    }

    @Override
    public void cierreMes() {
        saldo += saldo * 0.022;
        System.out.println("Rendimiento aplicado a cuenta de ahorro.");
    }
}