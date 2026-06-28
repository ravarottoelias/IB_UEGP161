package uegp161.poo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class CuentaBancaria {
    private Integer numeroCuenta;
    private BigDecimal cbu;
    private String alias;
    private double saldo;
    private String moneda;
    private LocalDate fechaApertura;
    private String estado;
    private Titular titular;
    private Ejecutivo ejecutivo;
    private List<Movimiento> movimientos;

    public CuentaBancaria() {
    }

    public Integer getNumeroCuenta() {
        return numeroCuenta;
    }

    public BigDecimal getCbu() {
        return cbu;
    }

    public String getAlias() {
        return alias;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getMoneda() {
        return moneda;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public String getEstado() {
        return estado;
    }

    public void setNumeroCuenta(Integer numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setCbu(BigDecimal cbu) {
        this.cbu = cbu;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ejecutivo getEjecutivo() {
        return ejecutivo;
    }

    public void setEjecutivo(Ejecutivo ejecutivo) {
        this.ejecutivo = ejecutivo;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    public List<Movimiento> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }

    
}