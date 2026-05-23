package arbolbinario;

public class ArbolBinario {

    private NodoAB raiz;

    public ArbolBinario(NodoAB raiz) {
        this.raiz = raiz;
    }

    public int obtenerAlturaMaxima() {
        return obtenerAlturaMaxima(raiz);
    }

    private int obtenerAlturaMaxima(NodoAB nodo) {

        if (nodo == null) {
            return 0;
        }

        int alturaIzquierda = obtenerAlturaMaxima(nodo.getIzquierdo());
        int alturaDerecha = obtenerAlturaMaxima(nodo.getDerecho());

        return Math.max(alturaIzquierda, alturaDerecha) + 1;
    }
}