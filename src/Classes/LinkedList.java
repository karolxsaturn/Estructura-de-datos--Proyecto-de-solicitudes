/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import javax.swing.JOptionPane;

/**
 *
 * @author Karol
 */
public class LinkedList<T> {

    //Atributes
    private Node head;
    private Node tail;

    //Constructors
    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    //Methods get and set
    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }

    //Methods
    public boolean isEmpty() {
        if (this.head == null && this.tail == null) {
            return true;
        } else {
            return false;
        }
    }

    public void leftInsert(T data) {
        if (isEmpty()) {
            Node oNew = new Node(data);
            this.head = oNew;
            this.tail = oNew;
        } else {
            Node oNew = new Node(data);
            //link(enlace)
            oNew.setLink(this.head);
            this.head = oNew;
        }
    }

    public void rightInsert(T data) {
        if (isEmpty()) {
            Node oNew = new Node(data);
            this.head = oNew;
            this.tail = oNew;
        } else {
            Node oNew = new Node(data);
            this.tail.setLink(oNew);
            this.tail = oNew;
        }
    }

    public T leftDelete() {
        T ret = null;

        if (!isEmpty()) {
            if (this.head == this.tail) {
                ret = (T) head.getData();
                this.head = null;
                this.tail = null;
            } else {
                ret = (T) head.getData();
                this.head = this.head.getLink();
            }

        } else {
            System.out.println("LinkedList is empty!!");
        }
        return ret;
    }

    public T rightDelete() {
        T ret = null;

        if (!isEmpty()) {

            if (this.head == this.tail) {
                ret = (T) head.getData();
                this.head = null;
                this.tail = null;
            } else {
                Node aux = this.head;

                // ciclo para recorrer la lista y quda un nodo antes del nodo tail
                while (aux.getLink() != this.tail) {
                    aux = aux.getLink();

                }
                ret = (T) this.tail.getData();

                // nodo tail se mueve a aux
                tail = aux;

                // nodo tail en su enlace se le asigna un null
                tail.setLink(null);

            }

        } else {
            System.out.println("Linked list is empty");
        }
        return ret;

    }

    public int countNodes() {
        int count = 0;

        if (!isEmpty()) {

            Node aux = this.head;
            count = 0;

            while (aux != null) {
                aux = aux.getLink();
                count++;
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked list is empty.");
        }
        return count;
    }

    public T deletePosition(int pos) {
        T data = null;
        if (!isEmpty()) {
            if (pos > 0 && pos <= this.countNodes()) {
                if (pos == 1) {
                    data = (T) this.head.getData();
                    this.head = this.head.getLink();
                } else {
                    Node aux = this.head;
                    for (int i = 1; i < pos - 1; i++) {
                        aux = aux.getLink();
                    }
                    if (aux.getLink().getLink() == null) {
                        tail = aux;
                    }
                    data = (T) aux.getLink().getData();
                    aux.setLink(aux.getLink().getLink());

                }
            } else {
                JOptionPane.showMessageDialog(null, "Wrong Position!!!");
            }
        }
        return data;
    }

    public void insertPosition(int pos, T data) {
        if (pos > 0 && pos <= this.countNodes() + 1) {
            Node aux = new Node(data);
            if (this.isEmpty()) {
                head = aux;
                tail = aux;
            } else if (pos == this.countNodes() + 1) {
                tail.setLink(aux);
                tail = aux;
            } else {
                Node aux2 = head;
                for (int i = 1; i < pos - 1; i++) {
                    aux2 = aux2.getLink();
                }
                if (pos == 1) {
                    aux.setLink(head);
                    head = aux;
                } else {
                    aux.setLink(aux2.getLink());
                    aux2.setLink(aux.getLink());
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Position");
        }
    }

    public void switchLL() {
        if (this.countNodes() >= 2) {
            int count = this.countNodes();

            Node aux = this.head;
            Node aux2 = this.head;

            for (int i = 1; i <= count - 1; i++) {
                this.insertPosition(1, (T) aux.getLink().getData());
                aux = aux.getLink();
            }

            this.tail = aux2;
            aux2.setLink(null);
        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 2 elements");
        }
    }

    public void switchAF() {
        if (this.countNodes() >= 2) {

        }
    }

    public void switchSecAndPen() {
        if (this.countNodes() >= 4) {
            T first, second, last;

            first = this.leftDelete();
            second = this.leftDelete();
            last = this.rightDelete();

            //intercambios
            //insertar el penultimo en la seg pos
            this.leftInsert(this.rightDelete());
            //inserto el seg en la penultima
            this.rightInsert(second);
            this.leftInsert(first);
            this.rightInsert(last);

        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 4 elements");
        }
    }

    public void switchHalfs() {
        if (this.countNodes() >= 2) {
            LinkedList<T> aux = new LinkedList();

            int count = this.countNodes() / 2;

            for (int i = 1; i <= count; i++) {
                aux.rightInsert(this.leftDelete());
            }

            T auxN = null;
            if (this.countNodes() % 2 != 0 || this.countNodes()==2) {
                auxN = this.leftDelete();
            }

            if (auxN != null) {
                this.rightInsert(auxN);
            }

            for (int i = 1; i <= count; i++) {
                this.rightInsert(aux.leftDelete());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 2 elements");
        }
    }
    public void switchParImpar() {
        int n = this.countNodes();

        if (n >= 2) {
            LinkedList<T> aux = new LinkedList<>();

            // Saca de dos en dos y los mete invertidos en la auxiliar
            for (int i = 1; i <= n / 2; i++) {
                T first = this.leftDelete();
                T second = this.leftDelete();

                aux.rightInsert(second);
                aux.rightInsert(first);
            }

            if (n % 2 != 0) {
                aux.rightInsert(this.leftDelete());
            }

            while (!aux.isEmpty()) {
                this.rightInsert(aux.leftDelete());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 2 elements");
        }
    }

    public void switchThirdAndAnte() {
        int n = this.countNodes();

        if (n >= 6) {
            
            T first, second, third, last, pen, ant;

            first = this.leftDelete();
            second = this.leftDelete();
            third = this.leftDelete();
            last = this.rightDelete();
            pen = this.rightDelete();
            ant = this.rightDelete();

            //intercambios
            //insertar el penultimo en la seg pos
            this.leftInsert(ant);
            this.rightInsert(third);
            this.leftInsert(second);
            this.rightInsert(pen);
            this.leftInsert(first);
            this.rightInsert(last);
        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 6 elements");
        }
    }

    public T deleteMiddle() {
        T ret = null;
        int n = this.countNodes();

        if (n >= 3 && n % 2 != 0) {
            LinkedList<T> aux = new LinkedList<>();

            int antes = n / 2;

            for (int i = 1; i <= antes; i++) {
                aux.rightInsert(this.leftDelete());
            }

            ret = this.leftDelete();

            while (!aux.isEmpty()) {
                this.leftInsert(aux.rightDelete());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs an odd number of elements, at least 3");
        }
        return ret;
    }

    public void rotate(int n) {
        int size = this.countNodes();

        if (size >= 2 && n > 0) {
            int veces = n % size;

            for (int i = 1; i <= veces; i++) {
                this.rightInsert(this.leftDelete());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked List needs at least 2 elements and n must be greater than 0");
        }
    }

}
