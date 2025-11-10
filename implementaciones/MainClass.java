package implementaciones;

import java.util.Iterator;
import excepciones.TreeException;

/**
 * Main.java
 *
 * Clase para demostrar el uso de BinarySearchTree.
 *
 * @author mdomitsu (Asumiendo autor original)
 */
public class MainClass {

    public static void main(String[] args) {
        System.out.println("--- Demostracion de BinarySearchTree ---");
        
        // 1. Crear el arbol e insertar elementos
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        System.out.println("\nInsertando: 8, 2, 9, 1, 4, 11");
        
        bst.insert(8);
        bst.insert(2);
        bst.insert(9);
        bst.insert(1);
        bst.insert(4);
        bst.insert(11);
        
        // 2. Mostrar propiedades iniciales
        try {
            System.out.println("\nRaiz: " + bst.getRootData()); // Debe ser 8
        } catch (TreeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Numero de Nodos: " + bst.getNumberNodes()); // Debe ser 6
        System.out.println("Altura: " + bst.getHeight()); // Debe ser 3
        
        // 3. Recorrido en orden
        System.out.println("Recorrido en Orden (toStringInOrder): " + bst.toStringInOrder()); // Debe ser [1, 2, 4, 8, 9, 11]
        
        // 4. Eliminación de nodos
        System.out.println("\nEliminando 4 (Hoja)...");
        bst.remove(4);
        System.out.println("Recorrido: " + bst.toStringInOrder()); // Debe ser [1, 2, 8, 9, 11]
        
        System.out.println("Eliminando 9 (Un hijo)...");
        bst.remove(9); // Se elimina el 9 y queda solo el 11
        System.out.println("Recorrido: " + bst.toStringInOrder()); // Debe ser [1, 2, 8, 11]

        System.out.println("Eliminando 8 (Raiz con dos hijos)...");
        bst.remove(8); // Se reemplaza por el nodo más pequeño del subárbol derecho (11)
        try {
            System.out.println("Nueva Raiz: " + bst.getRootData()); // Debe ser 11
        } catch (TreeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Recorrido: " + bst.toStringInOrder()); // Debe ser [1, 2, 11]
        
        System.out.println("\nArbol vacio: " + bst.empty()); // false
        bst.clear();
        System.out.println("Despues de clear, arbol vacio: " + bst.empty()); // true
    }
}