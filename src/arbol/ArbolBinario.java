
package arbol;

public class ArbolBinario {
    Nodo raiz;

    ArbolBinario() {
        this.raiz = null;
    }
    
    // Método para buscar un nodo con una clave específica
    public Nodo buscar(double precio) {
        return buscarRec(raiz, precio);
    }

    // Método recursivo para buscar un nodo con una clave específica
    private Nodo buscarRec(Nodo raiz, double precio) {
        // El nodo actual es nulo o la clave está en el nodo actual
        if (raiz == null || raiz.precio == precio)
            return raiz;

        // La clave es menor que la clave del nodo actual
        if (precio < raiz.precio)
            return buscarRec(raiz.izquierdo, precio);

        // La clave es mayor que la clave del nodo actual
        return buscarRec(raiz.derecho, precio);
    }

    public void insertar(double precio) {
        this.raiz = insertarRec(raiz, precio);
    }

    private Nodo insertarRec(Nodo raiz, double precio) {
        if (raiz == null) {
            raiz = new Nodo(precio);
            return raiz;
        }
        if (precio < raiz.precio) {
            raiz.izquierdo = insertarRec(raiz.izquierdo, precio);
        } else if (precio > raiz.precio) {
            raiz.derecho = insertarRec(raiz.derecho, precio);
        }
        return raiz;
    }

    // Métodos para recorridos inorden, preorden y postorden
    String recorridoInorden() {
        return recorridoInordenRec(raiz, "");
    }

    String recorridoInordenRec(Nodo raiz, String resultado) {
        if (raiz != null) {
            resultado = recorridoInordenRec(raiz.izquierdo, resultado);
            resultado += " ["+raiz.precio + "] ";
            resultado = recorridoInordenRec(raiz.derecho, resultado);
        }
        return resultado;
    }
    
    String recorridoPreorden() {
        return recorridoPreordenRec(raiz, "");
    }

    String recorridoPreordenRec(Nodo raiz, String resultado) {
        if (raiz != null) {
            resultado += " ["+raiz.precio + "] ";
            resultado = recorridoPreordenRec(raiz.izquierdo, resultado);
            resultado = recorridoPreordenRec(raiz.derecho, resultado);
        }
        return resultado;
    }

    String recorridoPostorden() {
        return recorridoPostordenRec(raiz, "");
    }

    String recorridoPostordenRec(Nodo raiz, String resultado) {
        if (raiz != null) {
            resultado = recorridoPostordenRec(raiz.izquierdo, resultado);
            resultado = recorridoPostordenRec(raiz.derecho, resultado);
            resultado += " ["+raiz.precio + "] ";
        }
        return resultado;
    }
}
