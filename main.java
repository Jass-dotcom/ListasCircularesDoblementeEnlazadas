package javaapplication28;

import java.util.*;
class Nodo {
    String dato;
    Nodo siguiente;
    
    public Nodo(String dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

class ListaCircular {
    private Nodo cabeza;
    private Nodo cola;
    
    public ListaCircular() {
        this.cabeza = null;
        this.cola = null;
    }
    
    // Método para agregar elementos
    public void agregar(String dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
            cola.siguiente = cabeza;
        } else {
            cola.siguiente = nuevoNodo;
            cola = nuevoNodo;
            cola.siguiente = cabeza; 
        }
    }
    
     public void agregarEnPosicion(int posicion, String dato) {
        if (posicion < 0 || posicion > tamanio()) {
            System.out.println("Posicion invalida");
            return;
        }
        
        Nodo nuevoNodo = new Nodo(dato);
        
        if (posicion == 0) { 
            if (cabeza == null) {
                cabeza = nuevoNodo;
                cola = nuevoNodo;
                cola.siguiente = cabeza;
            } else {
                nuevoNodo.siguiente = cabeza;
                cabeza = nuevoNodo;
                cola.siguiente = cabeza; 
            }
        } else if (posicion == tamanio()) { // Al final
            cola.siguiente = nuevoNodo;
            cola = nuevoNodo;
            cola.siguiente = cabeza;
        } else { // En medio
            Nodo actual = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                actual = actual.siguiente;
            }
            nuevoNodo.siguiente = actual.siguiente;
            actual.siguiente = nuevoNodo;
        }
    }
    
    // Método para eliminar en posición específica
    public void eliminarEnPosicion(int posicion) {
        if (cabeza == null || posicion < 0 || posicion >= tamanio()) {
            System.out.println("Posición inválida o lista vacía");
            return;
        }
        
        if (posicion == 0) { // Eliminar cabeza
            if (cabeza == cola) { // Solo un elemento
                cabeza = null;
                cola = null;
            } else {
                cabeza = cabeza.siguiente;
                cola.siguiente = cabeza; // Mantener circularidad
            }
        } else {
            Nodo actual = cabeza;
            for (int i = 0; i < posicion - 1; i++) {
                actual = actual.siguiente;
            }
            
            if (actual.siguiente == cola) { // Eliminar cola
                cola = actual;
            }
            actual.siguiente = actual.siguiente.siguiente;
        }
    }
    
    // Método para imprimir lista normal
    public void imprimirNormal() {
        if (cabeza == null) {
            System.out.println("Lista vacia");
            return;
        }
        
        Nodo actual = cabeza;
        int contador = 0;
        int tamanio = tamanio();
        
        System.out.print("\nLista normal: ");
        do {
            System.out.print(actual.dato);
            if (contador < tamanio - 1) System.out.print(" <-> ");
            actual = actual.siguiente;
            contador++;
        } while (actual != cabeza && contador < tamanio);
        System.out.println();
    }
    
    
    public void imprimirReversa() {
        if (cabeza == null) {
            System.out.println("Lista vacia");
            return;
        }
        
        
        String[] elementos = new String[tamanio()];
        Nodo actual = cabeza;
        
        for (int i = 0; i < elementos.length; i++) {
            elementos[i] = actual.dato;
            actual = actual.siguiente;
        }
        
        System.out.print("\nLista en reversa: ");
        for (int i = elementos.length - 1; i >= 0; i--) {
            System.out.print(elementos[i]);
            if (i > 0) System.out.print(" <-> ");
        }
        System.out.println();
    }
   

public void mostrarSiguientePorIndice(int indice) {
    if (cabeza == null) {
        System.out.println("La lista está vacía");
        return;
    }
    
    if (indice < 0 || indice >= tamanio()) {
        System.out.println("indice invalido. Debe estar entre 0 y " + (tamanio() - 1));
        return;
    }
    
    Nodo actual = cabeza;
    for (int i = 0; i < indice; i++) {
        actual = actual.siguiente;
    }
    
    System.out.println("\n Nodo en indice " + indice + ": " + actual.dato);
    System.out.println("️  El siguiente nodo es: " + actual.siguiente.dato);
    
    // Demostrar circularidad si es el último nodo
    if (actual.siguiente == cabeza) {
        System.out.println("Circularidad comprobada! Este apunta a la cabeza: " + cabeza.dato);
    }
}


    public int tamanio() {
        if (cabeza == null) return 0;
        
        int contador = 0;
        Nodo actual = cabeza;
        
        do {
            contador++;
            actual = actual.siguiente;
        } while (actual != cabeza);
        
        return contador;
    }
}

public class main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ListaCircular lista = new ListaCircular(); 
    
    
    lista.agregar("Fusagasuga");
    lista.agregar("Silvania");
    lista.agregar("Tibacuy");
    lista.agregar("Pasca");
    lista.agregar("Arbelaez");
    
    int op;
    
    do {
        System.out.println("\n------------ SELECCIONA LA ACCION ------------");
        System.out.println("1. Anadir en un indice especifico");
        System.out.println("2. Eliminar en un indice especifico");
        System.out.println("3. Imprimir lista en reversa");
        System.out.println("4. Imprimir lista normal");
        System.out.println("5. Verificar circularidad (test)");
        System.out.println("6. Comprobar ´siguiente nodo´ por indice");
        System.out.println("9. Salir");
        System.out.println("---------------------------------------------");
        System.out.print("> ");
        op = sc.nextInt();
        sc.nextLine();

        switch (op) {
            case 1:
                System.out.print("Ingresa el índice: ");
                int iAdd = sc.nextInt();
                sc.nextLine();
                System.out.print("Ingresa el nombre: ");
                String valor = sc.nextLine();
                lista.agregarEnPosicion(iAdd, valor);
                System.out.println("Elemento añadido correctamente.");
                break;

            case 2:
                System.out.print("Ingresa el índice: ");
                int iDel = sc.nextInt();
                lista.eliminarEnPosicion(iDel);
                System.out.println("Elemento eliminado correctamente.");
                break;

            case 3:
                lista.imprimirReversa();
                break;

            case 4:
                lista.imprimirNormal();
                break;
                
            case 5:
                
                System.out.println("Tamaño de la lista: " + lista.tamanio());
                System.out.println("La lista es circular - el último nodo apunta al primero");
                break;
                
            case 6:
                System.out.print("Ingresa el indice: ");
                int indice = sc.nextInt();
                
                lista.mostrarSiguientePorIndice(indice);
                break;

            case 9:
                System.out.println("Saliendo del programa...");
                break;

            default:
                System.out.println("Opción no válida, intenta nuevamente.");
                break;
        }

    } while (op != 9);

    sc.close();
}
}
