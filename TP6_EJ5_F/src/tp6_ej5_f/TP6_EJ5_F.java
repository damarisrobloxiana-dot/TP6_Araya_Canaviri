
package tp6_ej5_f;

public class TP6_EJ5_F {

    public static void main(String[] args) {
        
        Contador c1 = new Contador();
        Contador c2 = new Contador(10);
        Contador c3 = new Contador(-5);
        Contador c4 = new Contador(c2);

        System.out.println("Contador c1: " + c1.getCont());
        System.out.println("Contador c2: " + c2.getCont());
        System.out.println("Contador c3: " + c3.getCont());
        System.out.println("Contador c4: " + c4.getCont());

        c1.Incrementar();
        c1.Incrementar();

        System.out.println("\nDespues de incrementar c1 dos veces:");
        System.out.println("Contador c1: " + c1.getCont());

        c2.Decrementar();
        c2.Decrementar();

        System.out.println("\nDespues de decrementar c2 dos veces:");
        System.out.println("Contador c2: " + c2.getCont());

        c3.Decrementar();

        System.out.println("\nDespues de decrementar c3:");
        System.out.println("Contador c3: " + c3.getCont());

        System.out.println("\nContador c4 (copia de c2 antes de modificarlo): " + c4.getCont());
    
    }
    
}
