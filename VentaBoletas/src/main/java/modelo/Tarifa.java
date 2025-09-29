/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class Tarifa {
    private double precioCineColombia35mm = 8000;
    private double precioCineColombia3D= 9500;
    private double precioRoyalFilms35mm = 6500;
    private double precioRoyalFilms3D= 8500;

    public Tarifa() {
    }

    public double getPrecioCineColombia35mm() {
        return precioCineColombia35mm;
    }

    public void setPrecioCineColombia35mm(double precioCineColombia35mm) {
        this.precioCineColombia35mm = precioCineColombia35mm;
    }

    public double getPrecioCineColombia3D() {
        return precioCineColombia3D;
    }

    public void setPrecioCineColombia3D(double precioCineColombia3D) {
        this.precioCineColombia3D = precioCineColombia3D;
    }

    public double getPrecioRoyalFilms35mm() {
        return precioRoyalFilms35mm;
    }

    public void setPrecioRoyalFilms35mm(double precioRoyalFilms35mm) {
        this.precioRoyalFilms35mm = precioRoyalFilms35mm;
    }

    public double getPrecioRoyalFilms3D() {
        return precioRoyalFilms3D;
    }

    public void setPrecioRoyalFilms3D(double precioRoyalFilms3D) {
        this.precioRoyalFilms3D = precioRoyalFilms3D;
    }
    
    public double obtenerPrecioUnitario(String promotora, String tipoFuncion) {
        String promotoraNormalizada= promotora.trim().toLowerCase();
        String tipoFuncionNormalizada=tipoFuncion.trim().toLowerCase();

        boolean esCineColombia= promotoraNormalizada.startsWith("cine colombia");
        boolean esFuncion35mm =tipoFuncionNormalizada.startsWith("35");

        if (esCineColombia) {
            return esFuncion35mm ? precioCineColombia35mm : precioCineColombia3D;
        } else { 
            return esFuncion35mm ? precioRoyalFilms35mm : precioRoyalFilms3D;
        }
    } 
    
    @Override
    public String toString() {
        return "Tarifas: " + "precioCineColombia35mm=$" + precioCineColombia35mm + ", precioCineColombia3D=$"  + precioCineColombia3D +
            ", precioRoyalFilms35mm=$"  + precioRoyalFilms35mm + ", precioRoyalFilms3D=$"    + precioRoyalFilms3D +"}";
    }
}
