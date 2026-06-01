package exercise3;

public class CuentaCorriente extends Cuenta {

    public CuentaCorriente(Cliente cliente, double saldo) {
        super(cliente, saldo);
    }

    @Override
    public void cierreMes() {
        saldo -= saldo * 0.015;
        System.out.println("Cobro de mantenimiento aplicado.");
    }

    public void cobrarCheque() {
        saldo -= 3000;
    }
}