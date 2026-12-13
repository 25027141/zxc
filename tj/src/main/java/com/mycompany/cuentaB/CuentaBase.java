package com.mycompany.cuentabase;


// @Autor Gabriel Rivera Rodón 


abstract class CuentaBase {

    private int idCliente;
    private String nombre;
    private String apellido;
    private double montoActual;

    public double getMontoActual() {
        return montoActual;
    }
        
    protected void setMontoActual(double montoActual) {
       this.montoActual= montoActual;
    }

    public boolean depositar(double deposito) {
        double result = deposito + montoActual;

        if (deposito > 0) {
            this.montoActual = result;
            return true;
        } else {
            return false;
        }
    }

    public CuentaBase(int idCliente, String nombre, String apellido, double apertura) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.montoActual = apertura;
        
    }

}