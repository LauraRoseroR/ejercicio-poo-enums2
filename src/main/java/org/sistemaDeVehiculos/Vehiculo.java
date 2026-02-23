package org.sistemaDeVehiculos;

public class Vehiculo {
    String marca;
    TipoVehiculo tipo;

    public Vehiculo(String marca,TipoVehiculo tipo){
        this.marca=marca;
        this.tipo=tipo;
    }
    public void mostrarInformacion(){
        System.out.println("------------------------------------");
        System.out.println("Marca: "+marca);
        System.out.println("Tipo: "+tipo);
        System.out.println("Velocidad: "+tipo.getVelocidadMaxima());
        System.out.println("Ruedas: "+tipo.getNumeroRuedas());
        System.out.println("Vehiculo pesado: "+(tipo.esVehiculoPesado()?"Si":"No"));
        System.out.println("Valor de peaje: "+tipo.calcularPeaje());
        System.out.println("------------------------------------");

    }
}
