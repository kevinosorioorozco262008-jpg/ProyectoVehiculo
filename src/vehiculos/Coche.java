package vehiculos;

public class Coche extends Vehiculo implements Transportable {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    public void arrancar() {
        System.out.println("El coche " + getMarca() + " está arrancando.");
    }

    public void detener() {
        System.out.println("El coche " + getMarca() + " se ha detenido.");
    }

    public int capacidadTransporte() {
        return 5;
    }

    public String getInfo(boolean incluirDetalles) {
        if (incluirDetalles) return getInfo() + "\nDetalles del coche: " + numeroPuertas + " puertas";
        return getInfo();
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas;
    }
}