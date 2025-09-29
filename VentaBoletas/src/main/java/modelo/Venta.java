/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class Venta {
    private int numeroSala;
    private String promotora; 
    private String tipoFuncion; 
    private int numeroBoletas; 
    private double precioUnitario; 
    private boolean aplicaDescuento; 

    public Venta(int numeroSala, String promotora, String tipoFuncion, int numeroBoletas, double precioUnitario, boolean aplicaDescuento) {
        this.numeroSala = numeroSala;
        this.promotora = promotora;
        this.tipoFuncion = tipoFuncion;
        this.numeroBoletas = numeroBoletas;
        this.precioUnitario = precioUnitario;
        this.aplicaDescuento = aplicaDescuento;
    }

    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }

    public String getPromotora() {
        return promotora;
    }

    public void setPromotora(String promotora) {
        this.promotora = promotora;
    }

    public String getTipoFuncion() {
        return tipoFuncion;
    }

    public void setTipoFuncion(String tipoFuncion) {
        this.tipoFuncion = tipoFuncion;
    }

    public int getNumeroBoletas() {
        return numeroBoletas;
    }

    public void setNumeroBoletas(int numeroBoletas) {
        this.numeroBoletas = numeroBoletas;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public boolean isAplicaDescuento() {
        return aplicaDescuento;
    }

    public void setAplicaDescuento(boolean aplicaDescuento) {
        this.aplicaDescuento = aplicaDescuento;
    }
    
    public double calcularTotal() {
        double subtotal=precioUnitario*numeroBoletas;
        if (aplicaDescuento) subtotal =subtotal* 0.90;
            return subtotal;
    }
    
    @Override
    public String toString() {
        return "Venta: sala=" + numeroSala + ", promotora='" + promotora + '\'' +
               ", tipo='" + tipoFuncion + '\'' + ", boletas=" + numeroBoletas +
               ", precioUnitario=" + precioUnitario +
               ", descuento del 10% =" + (aplicaDescuento ? "Si" : "No") + "}";
    }
}
