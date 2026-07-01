
package Datos;

public class Viatico {

    int idViatico;
    String nombre;
    double monto;
    boolean estado;

    public Viatico() {
    }

    public Viatico(int idViatico, String nombre, double monto, boolean estado) {
        this.idViatico = idViatico;
        this.nombre = nombre;
        this.monto = monto;
        this.estado = estado;
    }

    public int getIdViatico() {
        return idViatico;
    }

    public void setIdViatico(int idViatico) {
        this.idViatico = idViatico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
