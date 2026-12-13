package com.mycompany.cuentabase;

// @Autor Gabriel Rivera Rodón 

public class TarjetaCredito extends CuentaBase {

    private double limiteCredito;

    public TarjetaCredito(int idCliente, String nombre, String apellido, double apertura, double limiteCredito) {
        super(idCliente, nombre, apellido, apertura);
        this.limiteCredito = limiteCredito;
    }

    public boolean sumaInteres() {
        double nuevoSaldo = getMontoActual() * 1.15;

        if (getMontoActual() < 0) {
            setMontoActual(nuevoSaldo);
            return true;
        } else {
            return false;
        }
    }
}
