
package tp6_ej4_f_d;
import java.util.Scanner;
public class TP6_EJ4_F_D {

    public static void main(String[] args) {
    
        Scanner lector = new Scanner(System.in);

        String nombre, numero;
        double tipo, importe;

        Cuenta C1 = new Cuenta();

        System.out.print("Nombre: ");
        nombre = lector.nextLine();

        System.out.print("Numero de cuenta: ");
        numero = lector.nextLine();

        System.out.print("Tipo de interes: ");
        tipo = lector.nextDouble();

        System.out.print("Saldo en USD: ");
        importe = lector.nextDouble();

        C1.setNombre(nombre);
        C1.setNumeroCuenta(numero);
        C1.setTipoInteres(tipo);
        C1.setSaldo(importe);

        Cuenta C2 = new Cuenta("Juan Fernández Rubio", "501558", 1.75, 300);

        Cuenta C3 = new Cuenta(C1);

        System.out.println("\nDatos de la cuenta 1");
        System.out.println("Nombre del titular: " + C1.getNombre());
        System.out.println("Número de cuenta: " + C1.getNumeroCuenta());
        System.out.println("Tipo de interes: " + C1.getTipoInteres());
        System.out.println("Saldo: " + C1.getSaldo());

        C1.ingreso(4000);

        System.out.println("\nNuevo saldo de C1: " + C1.getSaldo());

        System.out.println("\nDatos de la cuenta 2");
        System.out.println("Nombre del titular: " + C2.getNombre());
        System.out.println("Numero de cuenta: " + C2.getNumeroCuenta());
        System.out.println("Tipo de interés: " + C2.getTipoInteres());
        System.out.println("Saldo: " + C2.getSaldo());

        System.out.println("\nDatos de la cuenta 3");
        System.out.println("Nombre del titular: " + C3.getNombre());
        System.out.println("Numero de cuenta: " + C3.getNumeroCuenta());
        System.out.println("Tipo de interefes: " + C3.getTipoInteres());
        System.out.println("Saldo: " + C3.getSaldo());

        if (C3.Transferencia(C2, 10)) {
            System.out.println("\nTransferencia realizada");
        } else {
            System.out.println("\nNo se ha podido realizar la transferencia");
        }

        System.out.println("\nSaldo de cuenta 2: " + C2.getSaldo());
        System.out.println("Saldo de cuenta 3: " + C3.getSaldo());
    
    }
    
}
