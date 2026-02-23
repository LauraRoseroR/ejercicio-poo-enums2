package org.sistemaDeVehiculos;
import org.sistemaDeVehiculos.Vehiculo;
public class Main {
    public static void main(String[] args) {
        Vehiculo vehivulo1=new Vehiculo("Toyota",TipoVehiculo.AUTOMOVIL);
        Vehiculo vehivulo2=new Vehiculo("Harley",TipoVehiculo.MOTOCICLETA);
        Vehiculo vehivulo3=new Vehiculo("Nissan",TipoVehiculo.CAMION);

        vehivulo1.mostrarInformacion();
        vehivulo2.mostrarInformacion();
        vehivulo3.mostrarInformacion();

    }
}