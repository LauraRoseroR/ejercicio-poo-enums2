package org.sistemaDeVehiculos;

public enum TipoVehiculo {
    AUTOMOVIL(180,4),
    MOTOCICLETA(220,2),
    CAMION(120,6);
    private int velocidadMaxima;
    private int numeroRuedas;

    private TipoVehiculo(int velocidadMaxima, int numeroRuedas){
        this.velocidadMaxima=velocidadMaxima;
        this.numeroRuedas=numeroRuedas;
    }
    public boolean esVehiculoPesado(){
        boolean esPesado;
        if(this ==TipoVehiculo.CAMION){
            esPesado=true;
        }
        else
            esPesado=false;

        return esPesado;
    }
    public int getVelocidadMaxima(){
        return velocidadMaxima;
    }
    public int getNumeroRuedas(){
        return numeroRuedas;
    }
    public double calcularPeaje(){
        double peaje=0;
        switch (this){
            case AUTOMOVIL:
                peaje=10000;
                break;
            case MOTOCICLETA:
                peaje=5000;
                break;
            case CAMION:
                peaje=25000;
                break;
        }
        return peaje;
    }
}
