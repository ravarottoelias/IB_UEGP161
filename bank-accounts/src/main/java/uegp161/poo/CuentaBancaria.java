package uegp161.poo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CuentaBancaria {
    private Integer numeroCuenta;
    private BigDecimal cbu;
    private String alias;
    private double saldo;
    private String moneda;
    private LocalDate fechaApertura;
    private String estado;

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

    
}