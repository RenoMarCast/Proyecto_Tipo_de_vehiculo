package Modelo;

public class VehiculoAcuatico extends Vehiculo implements Vela {
    private String tipo;
    private byte capacidadPasajeros;

    public VehiculoAcuatico(short velocidadActual, short velocidadMaxima,
                            String tipo, byte capacidadPasajeros) {
        super(velocidadActual, velocidadMaxima);
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public byte getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(byte capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String recomendarVelocidad(short velocidadViento) {
        if (velocidadViento > 80) {
            velocidadActual = 0;
            return "Viento muy alto, no se recomienda salir a navegar";
        } else if (velocidadViento < 10) {
            return "Viento muy bajo, no se recomienda salir a navegar";
        } else {
            return "Condiciones adecuadas para navegar";
        }
    }

    @Override
    public String toString() {
        return "VehiculoAcuatico [tipo=" + tipo + ", capacidadPasajeros=" + capacidadPasajeros + "]";
    }
}