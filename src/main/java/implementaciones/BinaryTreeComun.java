package implementaciones;

import excepciones.TreeException;

public abstract class BinaryTreeComun<T extends Comparable<T>> {

    protected NodoArbolBinario<T> raiz;

    public BinaryTreeComun() {
        raiz = null;
    }

    public T getRootData() throws TreeException {
        if (raiz == null)
            throw new TreeException("El árbol está vacío");
        return raiz.dato;
    }

    public boolean empty() {
        return raiz == null;
    }

    public void clear() {
        raiz = null;
    }

    public int getHeight() {
        return getHeight(raiz);
    }

    private int getHeight(NodoArbolBinario<T> nodo) {
        if (nodo == null) return 0;
        int izq = getHeight(nodo.hijoIzq);
        int der = getHeight(nodo.hijoDer);
        return Math.max(izq, der) + 1;
    }

    public int getNumberNodes() {
        return getNumberNodes(raiz);
    }

    private int getNumberNodes(NodoArbolBinario<T> nodo) {
        if (nodo == null) return 0;
        return 1 + getNumberNodes(nodo.hijoIzq) + getNumberNodes(nodo.hijoDer);
    }
}
