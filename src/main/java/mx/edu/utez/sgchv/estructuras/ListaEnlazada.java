package mx.edu.utez.sgchv.estructuras;

import java.io.Serializable;

public class ListaEnlazada<T> implements Serializable {
    private Nodo<T> cabeza;
    private Nodo<T> ultimo;
    private int tamanio;

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamanio++;
    }

    public T obtener(int posicion) {
        if (posicion < 0 || posicion >= tamanio) {
            return null;
        }
        Nodo<T> aux = cabeza;
        for (int i = 0; i < posicion; i++) {
            aux = aux.getSiguiente();
        }
        return aux.getDato();
    }

    public boolean eliminar(T dato) {
        Nodo<T> anterior = null;
        Nodo<T> aux = cabeza;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                if (anterior == null) {
                    cabeza = aux.getSiguiente();
                } else {
                    anterior.setSiguiente(aux.getSiguiente());
                }
                if (aux == ultimo) {
                    ultimo = anterior;
                }
                tamanio--;
                return true;
            }
            anterior = aux;
            aux = aux.getSiguiente();
        }
        return false;
    }

    public boolean contiene(T dato) {
        Nodo<T> aux = cabeza;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public Nodo<T> getCabeza() {
        return cabeza;
    }

    public Object[] aArreglo() {
        Object[] arreglo = new Object[tamanio];
        Nodo<T> aux = cabeza;
        int i = 0;
        while (aux != null) {
            arreglo[i] = aux.getDato();
            aux = aux.getSiguiente();
            i++;
        }
        return arreglo;
    }
}
