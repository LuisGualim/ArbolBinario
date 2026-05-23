package arbolbinario;

public class Main {

    public static void main(String[] args) {

        NodoAB raiz = new NodoAB(1);

        NodoAB nodo2 = new NodoAB(2);
        NodoAB nodo3 = new NodoAB(3);
        NodoAB nodo4 = new NodoAB(4);
        NodoAB nodo5 = new NodoAB(5);
        NodoAB nodo6 = new NodoAB(6);

        raiz.setIzquierdo(nodo2);
        raiz.setDerecho(nodo3);

        nodo2.setIzquierdo(nodo4);
        nodo2.setDerecho(nodo5);

        nodo4.setIzquierdo(nodo6);

        ArbolBinario arbol = new ArbolBinario(raiz);

        System.out.println("La altura máxima del árbol binario es: "
                + arbol.obtenerAlturaMaxima());
    }
}