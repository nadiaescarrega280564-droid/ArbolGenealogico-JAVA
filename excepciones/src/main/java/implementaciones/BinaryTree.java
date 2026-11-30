package implementaciones;

import interfaces.ITreeIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BinaryTree<T> extends BinaryTreeComun<T> implements ITreeIterator<T> {

    // --- ITERADOR EN ORDEN (Izquierdo -> Raíz -> Derecho) ---
    class InorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pilaNodos;
        private NodoArbolBinario<T> nodoActual;

        public InorderIterator() {
            pilaNodos = new Stack<>();
            nodoActual = raiz;
            pushSubArbolIzquierdo(nodoActual);
        }

        private void pushSubArbolIzquierdo(NodoArbolBinario<T> nodoActual) {
            while (nodoActual != null) {
                pilaNodos.push(nodoActual);
                nodoActual = nodoActual.hijoIzq;
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            NodoArbolBinario<T> nodoSig = null;
            if (!pilaNodos.empty()) {
                nodoSig = pilaNodos.pop();
                pushSubArbolIzquierdo(nodoSig.hijoDer);
            } else {
                throw new NoSuchElementException();
            }
            return nodoSig.dato;
        }
    }

    // --- ITERADOR EN PREORDEN (Raíz -> Izquierdo -> Derecho) ---
    class PreorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pilaNodos;

        public PreorderIterator() {
            pilaNodos = new Stack<>();
            if (raiz != null) {
                pilaNodos.push(raiz);
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            if (pilaNodos.empty()) {
                throw new NoSuchElementException();
            }
            NodoArbolBinario<T> nodoActual = pilaNodos.pop();

            // Se mete primero el derecho para que el izquierdo salga antes
            if (nodoActual.hijoDer != null) {
                pilaNodos.push(nodoActual.hijoDer);
            }
            if (nodoActual.hijoIzq != null) {
                pilaNodos.push(nodoActual.hijoIzq);
            }

            return nodoActual.dato;
        }
    }

    // --- ITERADOR EN POSTORDEN (Izquierdo -> Derecho -> Raíz) ---
    class PostorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pilaSalida;

        public PostorderIterator() {
            pilaSalida = new Stack<>();
            if (raiz != null) {
                Stack<NodoArbolBinario<T>> pilaAux = new Stack<>();
                pilaAux.push(raiz);

                while (!pilaAux.empty()) {
                    NodoArbolBinario<T> actual = pilaAux.pop();
                    pilaSalida.push(actual);

                    if (actual.hijoIzq != null) {
                        pilaAux.push(actual.hijoIzq);
                    }
                    if (actual.hijoDer != null) {
                        pilaAux.push(actual.hijoDer);
                    }
                }
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaSalida.empty();
        }

        @Override
        public T next() {
            if (pilaSalida.empty()) {
                throw new NoSuchElementException();
            }
            return pilaSalida.pop().dato;
        }
    }

    // --- CONSTRUCTORES ---
    public BinaryTree() {
        raiz = null;
    }

    public BinaryTree(T datoRaiz) {
        raiz = new NodoArbolBinario<>(datoRaiz);
    }

    public BinaryTree(T datoRaiz, BinaryTree<T> arbolIzq, BinaryTree<T> arbolDer) {
        setTree(datoRaiz, arbolIzq, arbolDer);
    }

    private void setTree(T datoRaiz, BinaryTree<T> arbolIzq, BinaryTree<T> arbolDer) {
        raiz = new NodoArbolBinario<>(datoRaiz);

        if ((arbolIzq != null) && !arbolIzq.empty()) {
            raiz.hijoIzq = copy(arbolIzq.raiz);
        }
        if ((arbolDer != null) && !arbolDer.empty()) {
            raiz.hijoDer = copy(arbolDer.raiz);
        }
    }

    private NodoArbolBinario<T> copy(NodoArbolBinario<T> nodo) {
        NodoArbolBinario<T> nuevoNodo = new NodoArbolBinario<>(nodo.dato);

        if (nodo.hijoIzq != null) {
            nuevoNodo.hijoIzq = copy(nodo.hijoIzq);
        }
        if (nodo.hijoDer != null) {
            nuevoNodo.hijoDer = copy(nodo.hijoDer);
        }
        return nuevoNodo;
    }

    // --- MÉTODOS DE ITERADORES ---
    @Override
    public Iterator<T> getInorderIterator() {
        return new InorderIterator();
    }

    @Override
    public Iterator<T> getPreorderIterator() {
        return new PreorderIterator();
    }

    @Override
    public Iterator<T> getPostorderIterator() {
        return new PostorderIterator();
    }
}