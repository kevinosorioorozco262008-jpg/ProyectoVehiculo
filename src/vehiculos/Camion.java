package vehiculos;

public class Camion extends Vehiculo implements Transportable {
    private double capacidadCarga;

    public Camion(String marca, String modelo, int anio, double capacidadCarga) {
        super(marca, modelo, anio);
        this.capacidadCarga = capacidadCarga;
    }

    public void arrancar() {
        System.out.println("El camión " + getMarca() + " está encendiendo su motor diesel.");
    }

    public void detener() {
        System.out.println("El camión " + getMarca() + " ha frenado completamente.");
    }

    public int capacidadTransporte() {
        return (int) capacidadCarga;
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
}