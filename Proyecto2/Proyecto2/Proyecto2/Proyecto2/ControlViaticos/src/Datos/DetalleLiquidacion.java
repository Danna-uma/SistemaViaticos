
package Datos;

public class DetalleLiquidacion {

    int idLiquidacion, idViatico;
    double monto;
    String nombreViatico;

    public DetalleLiquidacion() {
    }

    public DetalleLiquidacion(int idLiquidacion, int idViatico, double monto, String nombreViatico) {
        this.idLiquidacion = idLiquidacion;
        this.idViatico = idViatico;
        this.monto = monto;
        this.nombreViatico = nombreViatico;
    }

    public int getIdLiquidacion() {
        return idLiquidacion;
    }

    public void setIdLiquidacion(int idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public int getIdViatico() {
        return idViatico;
    }

    public void setIdViatico(int idViatico) {
        this.idViatico = idViatico;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getNombreViatico() {
        return nombreViatico;
    }

    public void setNombreViatico(String nombreViatico) {
        this.nombreViatico = nombreViatico;
    }
}
