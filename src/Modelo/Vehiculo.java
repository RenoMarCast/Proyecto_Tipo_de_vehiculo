package Modelo;

public class Vehiculo {
    protected short velocidadActual;
    protected short velocidadMaxima;

    public Vehiculo(short velocidadActual, short velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    public short getVelocidadActual() {
        return velocidadActual;
    }
    public void setVelocidadActual(short velocidadActual) {
        this.velocidadActual = velocidadActual;
    }
    public short getVelocidadMaxima() {
        return velocidadMaxima;
    }
    public void setVelocidadMaxima(short velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public void acelerar(short aumento) {
        int nueva = velocidadActual + aumento;
        velocidadActual = (short) ((nueva > velocidadMaxima) ? velocidadMaxima : nueva);
    }

    public void frenar(short disminucion) {
        int nueva = velocidadActual - disminucion;
        velocidadActual = (short) ((nueva < 0) ? 0 : nueva);
    }
}