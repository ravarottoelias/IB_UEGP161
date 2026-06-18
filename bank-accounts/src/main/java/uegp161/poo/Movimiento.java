package uegp161.poo;

public class Movimiento {

    protected int id;
    protected String tipo;
    protected double monto;
    protected String moneda;
    protected String fecha;
    protected String descripcion;
    protected String estado;
    public Movimiento(int id, String tipo, double monto, String moneda, String fecha, String descripcion,
            String estado) {
        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.moneda = moneda;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public Movimiento() {
    }

    public int getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public double getMonto() {
        return monto;
    }

    public String getMoneda() {
        return moneda;
    }

    public String getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // public abstract String obtenerDetalle();

    
}