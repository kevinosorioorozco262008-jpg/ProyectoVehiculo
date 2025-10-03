package vehiculos;

public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Coche("Toyota", "Corolla", 2020, 4),
            new Moto("Honda", "CBR", 2022, "Deportiva"),
            new Camion("Volvo", "FM", 2021, 10.8)
        };

        for (Vehiculo v : vehiculos) {
            v.arrancar();
            v.detener();
            System.out.println(v.getInfo());
            System.out.println();
        }

        for (Vehiculo v : vehiculos) {
            if (v instanceof Coche) {
                System.out.println(((Coche) v).getInfo(true));
                System.out.println();
            }
        }

        System.out.println("Capacidad de transporte:");
        for (Vehiculo v : vehiculos) {
            if (v instanceof Transportable) {
                System.out.println(v.getClass().getSimpleName() + ": " + ((Transportable) v).capacidadTransporte());
            }
        }
    }
}