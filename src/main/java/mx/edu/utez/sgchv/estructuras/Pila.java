package mx.edu.utez.sgchv.estructuras;

import java.io.Serializable;

public class Pila<T> implements Serializable {
    private Nodo<T> tope;
    private int tamanio;

    public void apilar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamanio++;
    }

    public T desapilar() {
        if (tope == null) {
            return null;
        }
        T dato = tope.getDato();
        tope = tope.getSiguiente();
        tamanio--;
        return dato;
    }

    public T verTope() {
        if (tope == null) {
            return null;
        }
        return tope.getDato();
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public Nodo<T> getTope() {
        return tope;
    }

    public Object[] aArreglo() {
        Object[] arreglo = new Object[tamanio];
        Nodo<T> aux = tope;
        int i = 0;
        while (aux != null) {
            arreglo[i] = aux.getDato();
            aux = aux.getSiguiente();
            i++;
        }
        return arreglo;
    }
}
