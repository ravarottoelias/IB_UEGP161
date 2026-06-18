package uegp161.poo;

public class Transferencia extends Movimiento {

    private String cuentaOrigen;
    private String titularOrigen;

    public String getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(String cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public String getTitularOrigen() {
        return titularOrigen;
    }

    public void setTitularOrigen(String titularOrigen) {
        this.titularOrigen = titularOrigen;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public String getTitularDestino() {
        return titularDestino;
    }

    public void setTitularDestino(String titularDestino) {
        this.titularDestino = titularDestino;
    }

    public String getIdBancoOrigen() {
        return idBancoOrigen;
    }

    public void setIdBancoOrigen(String idBancoOrigen) {
        this.idBancoOrigen = idBancoOrigen;
    }

    public String getIdBancoDestino() {
        return idBancoDestino;
    }

    public void setIdBancoDestino(String idBancoDestino) {
        this.idBancoDestino = idBancoDestino;
    }

    private String cuentaDestino;
    private String titularDestino;

    private String idBancoOrigen;
    private String idBancoDestino;

    public Transferencia() {
    }

    // Getters y Setters
}