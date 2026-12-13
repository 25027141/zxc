package com.mycompany.cuentabase;

// @Autor Gabriel Rivera Rodón 

public class CuentaAhorro extends CuentaBase {

    public CuentaAhorro(int idCliente, String nombre, String apellido, double apertura) {
        super(idCliente, nombre, apellido, apertura);
    }

    public void invertir() {
        double nuevoSaldo = getMontoActual() * 1.1;
        setMontoActual(nuevoSaldo);
    }
}
