/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ventaboletas;
import modelo.Cliente;
import modelo.Tarifa;
import modelo.Venta;
import java.util.Scanner;

/**
 *
 * @author camilocardonasuarez
 */
public class VentaBoletas {

    private static double totalFacturadoCineColombia = 0.0;
    private static double totalFacturadoRoyalFilms= 0.0;
    private static int totalBoletas35mm = 0;
    private static int totalBoletas3D= 0;

    public static void main(String[] args) {
        Scanner teclado= new Scanner(System.in); 
        Tarifa tablaTarifas= new Tarifa();

        System.out.print("Cantidad de facturas a procesar: ");
        int cantidadFacturas= Integer.parseInt(teclado.nextLine());

        Cliente[] listadoClientes= new Cliente[cantidadFacturas];
        Venta[] listadoVentas=new Venta[cantidadFacturas];

        for (int indiceFactura=0; indiceFactura< cantidadFacturas; indiceFactura++) {
            procesarFactura(indiceFactura, teclado, tablaTarifas, listadoClientes, listadoVentas);
        }

        mostrarTotalesFinales();

        teclado.close();
    }

    private static void procesarFactura(int indiceFactura, Scanner teclado,Tarifa tablaTarifas, Cliente[] listadoClientes, Venta[] listadoVentas){

        System.out.println("\nFactura #" + (indiceFactura + 1));

        String nombreComprador= leerTexto(teclado, "Nombre comprador: ");
        boolean tieneTarjetaPromotora = leerSiNo(teclado, "¿Tiene tarjeta de descuento de la promotora? (si/no): ");
        String nombrePromotora= leerTexto(teclado, "Promotora (Cine Colombia / Royal Films): ");
        String tipoFuncion=leerTexto(teclado, "Tipo de función (35 mm / 3D): ");
        int cantidadBoletas= leerEntero(teclado, "Número de boletas: ");
        int numeroSala= leerEntero(teclado, "Número de sala (1 a 6): ");

        listadoClientes[indiceFactura]= new Cliente(nombreComprador, tieneTarjetaPromotora);

        double precioUnitario= tablaTarifas.obtenerPrecioUnitario(nombrePromotora, tipoFuncion);
        listadoVentas[indiceFactura] =new Venta(numeroSala,nombrePromotora,tipoFuncion,cantidadBoletas,precioUnitario,tieneTarjetaPromotora);

        double totalFactura= listadoVentas[indiceFactura].calcularTotal();
        actualizarAcumulados(listadoVentas[indiceFactura], totalFactura);

        imprimirResumenFactura(listadoClientes[indiceFactura], listadoVentas[indiceFactura], totalFactura);
    }

    private static String leerTexto(Scanner teclado, String prompt) {
        System.out.print(prompt);
        return teclado.nextLine();
    }
    
    
    
    private static boolean leerSiNo(Scanner teclado, String prompt) {
        System.out.print(prompt);
        String r= teclado.nextLine().trim().toLowerCase();
        return r.equals("si") || r.equals("sí") || r.equals("s");
    }

    
    private static int leerEntero(Scanner teclado, String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(teclado.nextLine());
    }
    private static void imprimirResumenFactura(Cliente cliente, Venta venta, double totalFactura) {
        System.out.println("\nResumen factura: ");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Promotora: " + venta.getPromotora());
        System.out.println("Tipo función: " + venta.getTipoFuncion());
        System.out.println("Número de boletas: " + venta.getNumeroBoletas());
        System.out.println("Tarjeta de descuento: " + (cliente.isTieneTarjeta() ? "Sí (10%)" : "No"));
        System.out.println("Total recibido por la venta: $" + totalFactura);
    }

    
    private static void actualizarAcumulados(Venta venta, double totalFactura) {
        String promotoraNormalizada =venta.getPromotora().trim().toLowerCase();
        String tipoFuncionNormalizada =venta.getTipoFuncion().trim().toLowerCase();

        if (promotoraNormalizada.startsWith("cine colombia")) {
            totalFacturadoCineColombia += totalFactura;
        } else {
            totalFacturadoRoyalFilms += totalFactura;
        }

        if (tipoFuncionNormalizada.startsWith("35")) {
            totalBoletas35mm += venta.getNumeroBoletas();
        } else {
            totalBoletas3D += venta.getNumeroBoletas();
        }
    }
    private static void mostrarTotalesFinales() {
        System.out.println("\nTotales por promotora:");
        System.out.println("Cine Colombia: $" + totalFacturadoCineColombia);
        System.out.println("Royal Films  : $" + totalFacturadoRoyalFilms);

        System.out.println("\nTipo de funcion con más boletas vendidas");
        if (totalBoletas35mm > totalBoletas3D) {
            System.out.println("35 mm con " + totalBoletas35mm + " boletas");
        } else if (totalBoletas3D > totalBoletas35mm) {
            System.out.println("3D con " + totalBoletas3D + " boletas");
        } else {
            System.out.println("Empate: 35 mm = " + totalBoletas35mm + " y 3D = " + totalBoletas3D);
        }
    }
}
