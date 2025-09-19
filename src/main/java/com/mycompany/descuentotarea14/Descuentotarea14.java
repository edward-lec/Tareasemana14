

package com.mycompany.descuentotarea14;

import java.util.Scanner;
public class Descuentotarea14 {

    public static void main(String[] args) {
   
       Scanner entrada = new Scanner(System.in);

        double valorCompra;
        double descuento;

        for (int i = 0; i < 3; i++) {
            System.out.println("Ingrese el valor de la compra:");
            valorCompra = entrada.nextDouble();
            
            System.out.println("Ingrese el porcentaje de descuento:");
            descuento = entrada.nextDouble();
            
            double valorDescuento = calcular_descuento(valorCompra, descuento);
            double totalPagar = valorCompra - valorDescuento;

            System.out.println("------------------------------------------------");
            System.out.println("El descuento de la compra es: $" + valorDescuento);
            System.out.println("El total a pagar es: $" + totalPagar);
            System.out.println("------------------------------------------------\n");
        }
    }

     public static double calcular_descuento(double valorCompra, double porcentajeDescuento) {
        double valorDescuento;
        valorDescuento = (valorCompra * porcentajeDescuento / 100);
        return valorDescuento;
    }
}

