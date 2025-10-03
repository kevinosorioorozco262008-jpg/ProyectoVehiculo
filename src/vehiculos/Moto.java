package vehiculos;

public class Moto extends Vehiculo implements Transportable {
    private String tipo;

    public Moto(String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        tipo = "Estandar";
    }

    public Moto(String marca, String modelo, int anio, String tipo) {
        super(marca, modelo, anio);
        this.tipo = tipo;
    }

    public void arrancar() {
        System.out.println("La moto " + getMarca() + " está rugiendo.");
    }

    public void detener() {
        System.out.println("La moto " + getMarca() + " se ha apagado.");
    }

    public int capacidadTransporte() {
        return 2;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}