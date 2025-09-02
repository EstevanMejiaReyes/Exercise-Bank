import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el saldo inicial: ");
            float saldoInicial = sc.nextFloat();
            
            System.out.print("Ingrese la tasa anual (%): ");
            float tasaAnual = sc.nextFloat();
            
            Cuenta cuenta = new Cuenta(saldoInicial, tasaAnual);
            
            System.out.print("Ingrese el valor a consignar: ");
            float consignacion = sc.nextFloat();
            cuenta.consignar(consignacion);
            
            System.out.print("Ingrese el valor a retirar: ");
            float retiro = sc.nextFloat();
            cuenta.retirar(retiro);
            
            System.out.print("Ingrese la comisión mensual: ");
            float comision = sc.nextFloat();
            cuenta.setComisionMensual(comision);
            
            cuenta.extractoMensual();
            cuenta.imprimir();
        }
    }
}