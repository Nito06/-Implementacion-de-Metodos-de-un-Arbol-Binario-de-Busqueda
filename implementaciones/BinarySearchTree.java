package implementaciones;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Importar la excepción si está en el paquete 'excepciones'
// import excepciones.TreeException;

/**
* BinarySearchTree.java
*
* Esta clase implementa un arbol binario de busqueda generico
*
* @param <T> Parámetro de tipo para los objetos a almacenarse
* en el arbol
*
* @author mdomitsu
*/
public class BinarySearchTree<T extends Comparable<T>>
extends BinaryTreeComun<T> {
/**
* Esta clase miembro implementa un iterador para recorrer
* un arbol binario en orden
*/
class InorderIterator implements Iterator<T>{
private LinkedListStackk<NodoArbolBinario<T>> pilaNodos;
private NodoArbolBinario<T> nodoActual;

public InorderIterator() {
// Pila para almacenar los nodos izquierdos
pilaNodos = new LinkedListStackk<>();
nodoActual = raiz;
}

@Override
public boolean hasNext() {
// Si aun hay nodos en la pila y el nodo actual no es nulo
return !pilaNodos.empty() || (nodoActual != null);
}
@Override
public T next() {
NodoArbolBinario<T> nodoSig = null;
// Encuentra el nodo mas a la izquierda sin hijo izquierdo
while(nodoActual != null) {
pilaNodos.push(nodoActual);
nodoActual = nodoActual.hijoIzq;
}
// Obten el nodo mas a la izquierda luego ve a su nodo derecho
if(!pilaNodos.empty()) {
nodoSig = pilaNodos.pop();
nodoActual = nodoSig.hijoDer;
}
else throw new NoSuchElementException();
return nodoSig.dato;
}
@Override
public void remove() {
throw new UnsupportedOperationException();
}
}

/**
* Crea un arbol binario de busqueda vacio.
*/
public BinarySearchTree() {
raiz = null;
}

// *** Métodos insert y remove que definen el BST ***

public void insert(T dato) {
raiz = insert(raiz, dato);
}

private NodoArbolBinario<T> insert(NodoArbolBinario<T> nodo, T dato) {
// Caso base
if(nodo == null) {
// Usar <T> para el constructor genérico
return new NodoArbolBinario<>(dato); 
}
// Casos recursivos
if(dato.compareTo(nodo.dato) < 0) {
nodo.hijoIzq = insert(nodo.hijoIzq, dato);
}
else {
nodo.hijoDer = insert(nodo.hijoDer, dato);
}
return nodo;
}

public void remove(T dato) {
raiz = remove(raiz, dato);
}

private NodoArbolBinario<T> remove(NodoArbolBinario<T> nodo, T dato) {
if(nodo == null) {
return null;
}
if(dato.compareTo(nodo.dato) == 0) {
if(nodo.hijoIzq == null && nodo.hijoDer== null) {
return null;
}
if(nodo.hijoIzq == null) {
return nodo.hijoDer;
}
if(nodo.hijoDer == null) {
return nodo.hijoIzq;
}
NodoArbolBinario<T> nodoMenor = findSmallestNode(nodo.hijoDer);
nodo.dato = nodoMenor.dato;
nodo.hijoDer = remove(nodo.hijoDer, nodoMenor.dato);
}
else if(dato.compareTo(nodo.dato) < 0) {
nodo.hijoIzq = remove(nodo.hijoIzq, dato);
}
else {
nodo.hijoDer = remove(nodo.hijoDer, dato);
}
return nodo;
}

protected NodoArbolBinario<T>
findSmallestNode(NodoArbolBinario<T> nodo) {
return nodo.hijoIzq == null? nodo:
findSmallestNode(nodo.hijoIzq);
}

// *** Métodos de Iterador ***

public Iterator<T> getInorderIterator() {
return new BinarySearchTree.InorderIterator();
}

public String toStringInOrder() {
Iterator<T> iter = getInorderIterator();
String s = "[";
if(iter.hasNext()) {
s += iter.next();
while(iter.hasNext())
s += ", " +iter.next();
}
s += "]";
return s;
}
}