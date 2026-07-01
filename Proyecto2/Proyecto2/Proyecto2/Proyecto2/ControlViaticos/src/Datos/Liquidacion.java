
package Datos;

public class Liquidacion {

    int idLiquidacion, idEmpleado;
    String fechaInicial, fechaFinal, horaSalida, horaLlegada, justificacion;
    double montoTotal;

    public Liquidacion() {
    }

    public Liquidacion(int idLiquidacion, int idEmpleado, String fechaInicial,
            String fechaFinal, String horaSalida, String horaLlegada,
            String justificacion, double montoTotal) {
        this.idLiquidacion = idLiquidacion;
        this.idEmpleado = idEmpleado;
        this.fechaInicial = fechaInicial;
        this.fechaFinal = fechaFinal;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
        this.justificacion = justificacion;
        this.montoTotal = montoTotal;
    }

    public int getIdLiquidacion() {
        return idLiquidacion;
    }

    public void setIdLiquidacion(int idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }
}
