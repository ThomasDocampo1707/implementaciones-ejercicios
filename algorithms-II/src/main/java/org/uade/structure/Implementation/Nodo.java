package org.uade.structure.Implementation;

public class Nodo {
    public Nodo getNext() {
        return next;
    }

    public void setNext(Nodo next) {
        this.next = next;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    private int value;
    private Nodo next;


        public Nodo(int value) {
            this.value = value;
            this.next = null;
        }
}
