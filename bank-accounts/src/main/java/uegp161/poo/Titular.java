package uegp161.poo;

import java.time.LocalDate;

public class Titular extends Persona {

    private LocalDate fechaAltaCliente;
    private String categoriaCliente;

    public LocalDate getFechaAltaCliente() {
        return fechaAltaCliente;
    }

    public void setFechaAltaCliente(LocalDate fechaAltaCliente) {
        this.fechaAltaCliente = fechaAltaCliente;
    }

    public String getCategoriaCliente() {
        return categoriaCliente;
    }

    public void setCategoriaCliente(String categoriaCliente) {
        this.categoriaCliente = categoriaCliente;
    }
}
