package mx.edu.utez.sgchv.servicio;

import mx.edu.utez.sgchv.modelo.Cliente;

public class Algoritmos {
    public static void mergeSort(Cliente[] arreglo) {
        if (arreglo.length <= 1) {
            return;
        }

        int mitad = arreglo.length / 2;
        Cliente[] izquierda = new Cliente[mitad];
        Cliente[] derecha = new Cliente[arreglo.length - mitad];
        for (int i = 0; i < mitad; i++) {
            izquierda[i] = arreglo[i];
        }
        for (int i = mitad; i < arreglo.length; i++) {
            derecha[i - mitad] = arreglo[i];
        }

        mergeSort(izquierda);
        mergeSort(derecha);

        mezclar(arreglo, izquierda, derecha);
    }

    private static void mezclar(Cliente[] arreglo, Cliente[] izquierda, Cliente[] derecha) {
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < izquierda.length && j < derecha.length) {
            String nombreIzquierda = quitarAcentos(izquierda[i].getNombreCompleto());
            String nombreDerecha = quitarAcentos(derecha[j].getNombreCompleto());
            if (nombreIzquierda.compareTo(nombreDerecha) <= 0) {
                arreglo[k] = izquierda[i];
                i++;
            } else {
                arreglo[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < izquierda.length) {
            arreglo[k] = izquierda[i];
            i++;
            k++;
        }
        while (j < derecha.length) {
            arreglo[k] = derecha[j];
            j++;
            k++;
        }
    }

    public static Cliente busquedaBinaria(Cliente[] arreglo, String id) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int mitad = (inicio + fin) / 2;
            int comparacion = arreglo[mitad].getId().compareTo(id);

            if (comparacion == 0) {
                return arreglo[mitad];
            } else if (comparacion < 0) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }
        return null;
    }

    public static String quitarAcentos(String texto) {
        return texto.toLowerCase()
                .replace("á", "a").replace("é", "e").replace("í", "i")
                .replace("ó", "o").replace("ú", "u").replace("ü", "u").replace("ñ", "n");
    }
}
