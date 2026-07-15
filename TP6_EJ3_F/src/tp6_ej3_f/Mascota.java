
package tp6_ej3_f;

public class Mascota {

    private String nombre;
    private String raza;
    private int edad;
    private double peso;
    private int codigo;

    public String GetNombre() {
        return nombre;
    }

    public void SetNombre(String nombre) {
        this.nombre = nombre;
    }

    public String GetRaza() {
        return raza;
    }

    public void SetRaza(String raza) {
        this.raza = raza;
    }

    public int GetEdad() {
        return edad;
    }

    public void SetEdad(int edad) {
        this.edad = edad;
    }

    public double GetPeso() {
        return peso;
    }

    public void SetPeso(double peso) {
        this.peso = peso;
    }

    public int GetCodigo() {
        return codigo;
    }

    public void SetCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void ImprimirDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Codigo: " + codigo);
    }
}