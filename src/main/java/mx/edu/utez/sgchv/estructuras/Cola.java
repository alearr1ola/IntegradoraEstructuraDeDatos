package mx.edu.utez.sgchv.estructuras;

import java.io.Serializable;

public class Cola<T> implements Serializable {
    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamanio;

    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (frente == null) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamanio++;
    }

    public T desencolar() {
        if (frente == null) {
            return null;
        }
        T dato = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return dato;
    }

    public T verFrente() {
        if (frente == null) {
            return null;
        }
        return frente.getDato();
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public Nodo<T> getFrente() {
        return frente;
    }

    public Object[] aArreglo() {
        Object[] arreglo = new Object[tamanio];
        Nodo<T> aux = frente;
        int i = 0;
        while (aux != null) {
            arreglo[i] = aux.getDato();
            aux = aux.getSiguiente();
            i++;
        }
        return arreglo;
    }
}
