
package tp6_ej5_f;

public class Contador {
    private int cont;

    public Contador() {
        cont = 0;
    }
    public Contador(int cont) {
        if (cont >= 0) {
            this.cont = cont;
        } else {
            this.cont = 0;
        }
    }
    public Contador(Contador c) {
        this.cont = c.cont;
    }

    public int getCont() {
        return cont;
    }

    
    public void setCont(int cont) {
        if (cont >= 0) {
            this.cont = cont;
        } else {
            this.cont = 0;
        }
    }

    public void Incrementar() {
        cont++;
    }

    public void Decrementar() {
        cont--;

        if (cont < 0) {
            cont = 0;
        }
    }
}
