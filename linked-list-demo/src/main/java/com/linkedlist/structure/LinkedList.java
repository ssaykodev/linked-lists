package com.linkedlist.structure;

import com.linkedlist.model.Node;

public class LinkedList {

    private Node head;
    private Node tail;
    private int size;

    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // HELPERS --------------------------------------------------
    private boolean isListEmpty() {
        if (isEmpty()) {
            System.out.println("La lista está vacía.");
            return true;
        }
        return false;
    }

    private void convertNewNodeToHeadAndTail(Node newNode) {
        this.head = newNode;
        this.tail = newNode;
    }

    // PUBLIC METHODS --------------------------------------------------
    public void insertAtHead(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            convertNewNodeToHeadAndTail(newNode);
        } else {
            newNode.next = this.head;
            this.head = newNode;
        }
        this.size++;
    }

    public void insertAtTail(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            convertNewNodeToHeadAndTail(newNode);
        } else {
            this.tail.next = newNode;
            this.tail = newNode;
        }
        this.size++;
    }

    public void deleteHeadNode() {
        if (isListEmpty()) {
            return;
        }
        this.head = this.head.next;
        if (this.head == null) {
            this.tail = null;
        }
        this.size--;
        System.out.println("Se removió el nodo HEAD.");
    }

    public void deleteTailNode() {
        if (isListEmpty()) {
            return;
        }

        if (this.head == this.tail) {
            this.head = null;
            this.tail = null;
            this.size--;
            System.out.println("Se removió el único nodo (HEAD y TAIL).");
            return;
        }

        Node current = this.head;
        while (current.next != this.tail) {
            current = current.next;
        }
        current.next = null;
        this.tail = current;
        this.size--;
        System.out.println("Se removió el nodo TAIL.");
    }

    public void deleteByData(int data) {
        if (isListEmpty()) {
            return;
        }

        if (this.head.data == data) {
            deleteHeadNode();
            return;
        }

        if (this.tail.data == data) {
            deleteTailNode();
            return;
        }

        // Nodo intermedio
        Node current = this.head;
        while (current.next != null) {
            if (current.next.data == data) {
                current.next = current.next.next;
                this.size--;
                System.out.println("Se removió el nodo intermedio con valor: " + data);
                return;
            }
            current = current.next;
        }

        System.out.println("No se encontró un nodo con el valor: " + data);
    }

    public Node searchByData(int data) {
        if (isListEmpty()) {
            return null;
        }

        Node current = this.head;
        while (current != null) {
            if (current.data == data) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public Node getPreviousNodeByData(int data) {
        if (isListEmpty()) {
            return null;
        }

        // El nodo buscado es el head, es decir, no tiene nodo previo por definición
        if (this.head.data == data) {
            System.out.println("El nodo con valor " + data + " es el HEAD, no tiene nodo previo.");
            return null; // Retornar null
        }

        Node current = this.head;
        while (current.next != null) {
            if (current.next.data == data) {
                return current;
            }
            current = current.next;
        }

        // Llegó al final sin encontrar el valor
        System.out.println("No se encontró un nodo con el valor: " + data);
        return null;
    }

    public void orderListFromLowestToHighest() {
        // Lista vacia o un solo nodo, no hay necesidad de ordenamiento
        if (isEmpty() || this.head == this.tail) {
            return;
        }

        // Utilizar bubble sort aqui...
        boolean swapped;

        // Do-while ejecuta luego revisa la condicion...
        do {
            swapped = false;
            Node current = this.head;

            // recorrer la lista completa
            while (current.next != null) {
                if (current.data > current.next.data) {
                    int temp_data = current.data;
                    current.data = current.next.data;
                    current.next.data = temp_data;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);

        System.out.println("Lista ordenada correctamente (Orden: menor a mayor)");
    }

    public void orderListFromHighestToLowest() {
        // Lista vacia o un solo nodo, no hay necesidad de ordenamiento
        if (isEmpty() || this.head == this.tail) {
            return;
        }

        // Utilizar bubble sort aqui...
        boolean swapped;

        // Do-while ejecuta luego revisa la condicion...
        do {
            swapped = false;
            Node current = this.head;

            // recorrer la lista completa
            while (current.next != null) {
                if (current.data < current.next.data) {
                    int temp_data = current.data;
                    current.data = current.next.data;
                    current.next.data = temp_data;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);

        System.out.println("Lista ordenada correctamente (Orden: menor a mayor)");
    }

    public void removeDuplicatesFromList() {
        // Lista vacia o un solo nodo, no hay necesidad de ordenamiento
        if (isEmpty() || this.head == this.tail) {
            return;
        }

        int removedCount = 0;
        Node current = this.head;

        while (current != null) {
            // runner nos permitira encontrar duplicados del nodo actual en las demas posiciones...
            Node runner = current;

            while (runner.next != null) {
                if (runner.next.data == current.data) {
                    // Saltar el nodo duplicado (conectar con el siguiente del siguiente)
                    runner.next = runner.next.next;
                    this.size--;
                    removedCount++;

                    // Si runner es ultimo, actualizar a la cola.
                    if (runner.next == null) {
                        this.tail = runner;
                    }
                } else {
                    runner = runner.next;
                }
            }

            current = current.next;
        }

        if (removedCount > 0) {
            System.out.println("Se eliminaron " + removedCount + " duplicado(s).");
        } else {
            System.out.println("No se encontraron duplicados.");
        }
    }

    public void printList() {
        if (this.head == null) {
            System.out.println("[ lista vacía ]");
            return;
        }
        Node current = this.head;
        System.out.print("HEAD → ");
        while (current != null) {
            System.out.print("[" + current.data + "]");
            if (current.next != null) {
                System.out.print(" → ");
            }
            current = current.next;
        }
        System.out.println(" → NULL");
    }

    // GETTERS --------------------------------------------------
    public Node getHead() {
        return head;
    }

    public Node getTail() {
        return tail;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
