package com.linkedlist;

import com.linkedlist.model.Node;
import com.linkedlist.structure.LinkedList;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("       DEMO: LISTA ENLAZADA SIMPLE           ");
        System.out.println("==============================================\n");

        LinkedList list = new LinkedList();

        // ── 1. INSERCIÓN ──────────────────────────────────────────
        System.out.println("── 1. INSERCIÓN ─────────────────────────────");

        list.insertAtTail(10);
        list.insertAtTail(40);
        list.insertAtTail(20);
        list.insertAtTail(10);  // duplicado
        list.insertAtHead(50);
        list.insertAtHead(30);
        list.insertAtTail(10);  // duplicado

        System.out.print("Lista inicial:       ");
        list.printList();
        System.out.println("Tamaño: " + list.getSize());
        System.out.println();

        // ── 2. BÚSQUEDA ───────────────────────────────────────────
        System.out.println("── 2. BÚSQUEDA ──────────────────────────────");

        int target = 40;
        Node found = list.searchByData(target);
        if (found != null) {
            System.out.println("Nodo encontrado con valor: " + found.data);
        } else {
            System.out.println("No se encontró el valor: " + target);
        }

        int prevTarget = 20;
        Node prev = list.getPreviousNodeByData(prevTarget);
        if (prev != null) {
            System.out.println("Nodo previo al [" + prevTarget + "]: " + prev.data);
        }
        System.out.println();

        // ── 3. ELIMINACIÓN ────────────────────────────────────────
        System.out.println("── 3. ELIMINACIÓN ───────────────────────────");

        list.deleteByData(40);       // nodo intermedio
        System.out.print("Eliminando [40]:     ");
        list.printList();

        list.deleteHeadNode();       // eliminar head
        System.out.print("Eliminando HEAD:     ");
        list.printList();

        list.deleteTailNode();       // eliminar tail
        System.out.print("Eliminando TAIL:     ");
        list.printList();

        list.deleteByData(99);       // valor que no existe
        System.out.println();

        // ── 4. ELIMINAR DUPLICADOS ────────────────────────────────
        System.out.println("── 4. ELIMINAR DUPLICADOS ───────────────────");

        System.out.print("Antes:               ");
        list.printList();

        list.removeDuplicatesFromList();

        System.out.print("Después:             ");
        list.printList();
        System.out.println();

        // ── 5. ORDENAMIENTO ───────────────────────────────────────
        System.out.println("── 5. ORDENAMIENTO ──────────────────────────");

        list.insertAtTail(35);
        list.insertAtTail(5);
        list.insertAtHead(25);

        System.out.print("Sin ordenar:         ");
        list.printList();

        list.orderListFromLowestToHighest();
        System.out.print("Menor a mayor:       ");
        list.printList();

        list.orderListFromHighestToLowest();
        System.out.print("Mayor a menor:       ");
        list.printList();
        System.out.println();

        // ── 6. ESTADO FINAL ───────────────────────────────────────
        System.out.println("── 6. ESTADO FINAL ──────────────────────────");
        System.out.println("HEAD:    " + list.getHead().data);
        System.out.println("TAIL:    " + list.getTail().data);
        System.out.println("Tamaño:  " + list.getSize());
        System.out.println("¿Vacía?: " + list.isEmpty());

        // My signature B)
        System.out.println("Made by SSAYKO");
    }
}
