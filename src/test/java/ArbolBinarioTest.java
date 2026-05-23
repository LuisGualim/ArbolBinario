import arbolbinario.ArbolBinario;
import arbolbinario.NodoAB;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ArbolBinarioTest {

    @Test
    public void deberiaRetornarCeroCuandoArbolEstaVacio() {

        ArbolBinario arbol = new ArbolBinario(null);

        assertEquals(0, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarUnoCuandoSoloTieneRaiz() {

        NodoAB raiz = new NodoAB(1);

        ArbolBinario arbol = new ArbolBinario(raiz);

        assertEquals(1, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarAlturaTres() {

        NodoAB raiz = new NodoAB(1);

        NodoAB nodo2 = new NodoAB(2);
        NodoAB nodo3 = new NodoAB(3);
        NodoAB nodo4 = new NodoAB(4);

        raiz.setIzquierdo(nodo2);
        raiz.setDerecho(nodo3);

        nodo2.setIzquierdo(nodo4);

        ArbolBinario arbol = new ArbolBinario(raiz);

        assertEquals(3, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarAlturaCuatro() {

        NodoAB raiz = new NodoAB(1);

        NodoAB nodo2 = new NodoAB(2);
        NodoAB nodo3 = new NodoAB(3);
        NodoAB nodo4 = new NodoAB(4);
        NodoAB nodo5 = new NodoAB(5);

        raiz.setIzquierdo(nodo2);
        nodo2.setIzquierdo(nodo3);
        nodo3.setIzquierdo(nodo4);
        nodo4.setIzquierdo(nodo5);

        ArbolBinario arbol = new ArbolBinario(raiz);

        assertEquals(5, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarAlturaBalanceada() {

        NodoAB raiz = new NodoAB(1);

        NodoAB nodo2 = new NodoAB(2);
        NodoAB nodo3 = new NodoAB(3);
        NodoAB nodo4 = new NodoAB(4);
        NodoAB nodo5 = new NodoAB(5);
        NodoAB nodo6 = new NodoAB(6);
        NodoAB nodo7 = new NodoAB(7);

        raiz.setIzquierdo(nodo2);
        raiz.setDerecho(nodo3);

        nodo2.setIzquierdo(nodo4);
        nodo2.setDerecho(nodo5);

        nodo3.setIzquierdo(nodo6);
        nodo3.setDerecho(nodo7);

        ArbolBinario arbol = new ArbolBinario(raiz);

        assertEquals(3, arbol.obtenerAlturaMaxima());
    }
}