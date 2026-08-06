package uegp161.poo;

public class Titular extends Persona {

    private String fechaAltaCliente;
    private String categoriaCliente;

    public String getFechaAltaCliente() {
        return fechaAltaCliente;
    }

    public void setFechaAltaCliente(String fechaAltaCliente) {
        this.fechaAltaCliente = fechaAltaCliente;
    }

    public String getCategoriaCliente() {
        return categoriaCliente;
    }

    public void setCategoriaCliente(String categoriaCliente) {
        this.categoriaCliente = categoriaCliente;
    }
}
