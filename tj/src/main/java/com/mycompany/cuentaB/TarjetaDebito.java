package com.mycompany.cuentabase;

// @Autor Gabriel Rivera Rodón 

public class TarjetaDebito extends CuentaBase {

    public TarjetaDebito(int idCliente, String nombre, String apellido, double apertura) {
        super(idCliente, nombre, apellido, apertura);
    }

    public boolean retirar(double retiro) {
        double nuevoSaldo = getMontoActual() - retiro;

        if (retiro > 0 && retiro <= getMontoActual()) {
            setMontoActual(nuevoSaldo);
            return true;
        } else {
            return false;
        }
    }
}
