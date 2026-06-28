package uegp161.poo;

public class Ejecutivo extends Persona {

    private String legajo;
    private String Sector;
    private String Sucursal;

    
    public String getLegajo() {
        return legajo;
    }
    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }
    public String getSector() {
        return Sector;
    }
    public void setSector(String sector) {
        Sector = sector;
    }
    public String getSucursal() {
        return Sucursal;
    }
    public void setSucursal(String sucursal) {
        Sucursal = sucursal;
    }

    
}
