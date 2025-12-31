
package arbol;

public class Nodo {
    double precio;
    Nodo izquierdo, derecho;

    public Nodo(double item) {
        this.precio = item;
        this.izquierdo = null;
        this.derecho = null;
    }
}
