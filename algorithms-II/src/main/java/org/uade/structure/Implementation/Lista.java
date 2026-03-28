package org.uade.structure.Implementation;

import org.uade.structure.definition.LinkedListADT;

public class Lista implements LinkedListADT{


    Nodo head;

    @Override
    public void add(int value) {
        boolean notInserted = true;
        Nodo aux;

        if (isEmpty()) {
            head = new Nodo(value);

        } else {
            aux=head;
            while (notInserted){
                if(aux.getNext()==null){
                    aux.setNext(new Nodo(value));
                    notInserted=false;
                }
                aux = aux.getNext();
            }

        }
    }



    @Override
    public void insert(int index, int value) {
if (isEmpty()) throw new RuntimeException("la lista esta vacia");
if (index > size()) throw new RuntimeException("Estas intentando agregar un valor por fuera del rango");

    }

    @Override
    public void remove(int index) {

    }

    @Override
    public int get(int index) {
        return 0;
    }

    @Override
    public int size() {
        Nodo aux=head;
        int size = 0;

    while (aux != null) {
        aux = aux.getNext();
        size++;
    }


    return size;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
