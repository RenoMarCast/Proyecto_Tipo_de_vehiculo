package Modelo;

public class VehiculoTerrestre extends Vehiculo implements Motor {
    private byte cantidadLlantas;
    private String uso;

    public VehiculoTerrestre(short velocidadActual, short velocidadMaxima,
                             byte cantidadLlantas, String uso) {
        super(velocidadActual, velocidadMaxima);
        this.cantidadLlantas = cantidadLlantas;
        this.uso = uso;
    }

    public byte getCantidadLlantas() {
        return cantidadLlantas;
    }

    public void setCantidadLlantas(byte cantidadLlantas) {
        this.cantidadLlantas = cantidadLlantas;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    @Override
    public short calcularRevolucionesMotor(short fuerza, short radio) {
        return (short) (fuerza * radio);
    }

    @Override
    public String toString() {
        return "VehiculoTerrestre [cantidadLlantas=" + cantidadLlantas + ", uso=" + uso + "]";
    }
}