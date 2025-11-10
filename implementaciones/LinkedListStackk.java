package implementaciones;

import java.util.NoSuchElementException;

/**
 * LinkedListStack.java
 *
 * Clase que implementa una Pila simple utilizando nodos
 * de lista enlazada.
 *
 * @param <T> El tipo de dato a almacenar en la pila.
 *
 * @author mdomitsu (Asumiendo autor original)
 */
public class LinkedListStackk<T> {
    // Clase interna para el nodo de la lista enlazada
    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> top; // Referencia al tope de la pila

    /**
     * Crea una pila vacía.
     */
    public LinkedListStackk() {
        this.top = null;
    }

    /**
     * Agrega un elemento a la cima de la pila (push).
     * @param data El elemento a agregar.
     */
    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
    }

    /**
     * Remueve y devuelve el elemento de la cima de la pila (pop).
     * @return El elemento de la cima.
     * @throws NoSuchElementException si la pila está vacía.
     */
    public T pop() {
        if (empty()) {
            throw new NoSuchElementException("La pila está vacía.");
        }
        T data = top.data;
        top = top.next;
        return data;
    }

    /**
     * Verifica si la pila está vacía.
     * @return true si la pila no contiene elementos, false en caso contrario.
     */
    public boolean empty() {
        return top == null;
    }
}