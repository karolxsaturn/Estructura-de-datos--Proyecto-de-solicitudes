/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import javax.swing.JOptionPane;

/**
 *
 * @author aa708
 */
//Karol Elisa Pastrana Gutiérrez
public class Queue<T> {

    //attributes 
    private int front;
    private int rear;
    private T array[];

    //constructors
    public Queue(int size) {
        if (size > 0) {
            front = -1;
            rear = -1;
            array = (T[]) new Object[size];
        } else {
            System.out.println("Error, queue needs at least 2 objects");
        }
    }

    //methods
    public boolean isEmpty() {
        if (front == -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull() {
        if (front == 0 && rear == array.length - 1) {
            return true;
        } else if (rear == front - 1) {
            return true;
        } else {
            return false;
        }
    }

    public void insert(T objT) {
        if (!isFull()) {
            if (isEmpty()) {//cuando esta vacía y es el primer objeto
                front = 0;
                rear = 0;
            } else if (rear == array.length - 1 && front > 0) {//cuando se hace circular
                rear = 0;
            } else {//cuando es cola simple
                rear++;
            }
            array[rear] = objT;
        } else {
            System.out.println("Queue is full!!");
        }
    }

    public T delete() {
        T objRet = null;

        if (!isEmpty()) {

            if (front == rear) {//cuando hay un solo elemento
                objRet = array[front];
                front = -1;
                rear = -1;
            } else if (front == array.length - 1) {//cola circular
                objRet = array[front];
                front = 0;
            } else {//cola simple
                objRet = array[front];
                front++;
            }
        } else {
            System.out.println("Queue is empty!!");
        }
        return objRet;
    }

    //devolver el numero de elementos (length)
    public int length() {
        int lgth = 0;
        if (isEmpty()) { //no hay elementos en la cola
            return 0;
        } else if (front > rear) { //cuando es cola circular
            lgth = array.length - (front - rear - 1);
        } else {
            lgth = rear - front + 1; //cuando es cola simple
        }
        return lgth;
    }

    //lee un elemento del frente sin sacarlo
    public T get(int i) {
        if (i < 0 || i >= length()) {
            return null;
        }
        return array[(front + i) % array.length];
    }

    public void switchQ() {
        if (this.length() >= 2) {
            Stack<T> auxS = new Stack(this.length());

            //de la cola a la pila
            while (!this.isEmpty()) {
                auxS.push(this.delete());
            }
            //del auxiliar a la cola (ya invertidos)
            while (!auxS.isEmpty()) {
                this.insert(auxS.pop());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Queue should have two elements");
        }
    }

    public void moveNPositions(int n) {
        if (this.length() >= 2) {
            for (int i = 0; i < n; i++) {
                this.insert(this.delete());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue should have two elements");
        }
    }

    public void insertPosition(T objT, int pos) {
        if (!this.isFull()) {
            if (pos > 0 && pos <= this.length()) {

                int count = this.length();
                for (int i = 0; i < count; i++) {
                    if (i == pos - 1) {
                        this.insert(objT);
                    }
                    this.insert(this.delete());
                }

            } else if (pos == this.length() + 1) {
                this.insert(objT);
            } else {
                JOptionPane.showMessageDialog(null, "Wrong position");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue is full!!");
        }
    }

    public void deletePosition(int pos) {
        if (!this.isEmpty()) {
            if (pos > 0 && pos <= this.length()) {
                int count = this.length();
                for (int i = 0; i < count; i++) {
                    if (i == pos - 1) {
                        this.delete();
                    } else {
                        this.insert(this.delete());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Wrong position");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue is empty!!");
        }
    }

    public void switchEvenAndOdd() {
        if (!this.isEmpty()) {
            T pair1, pair2;
            for (int i = 0; i < this.length() / 2; i++) {
                pair1 = this.delete();
                pair2 = this.delete();

                this.insert(pair2);
                this.insert(pair1);
            }

            if (this.length() % 2 == 1) {
                this.insert(this.delete());
            }

        } else {
            JOptionPane.showMessageDialog(null, "Queue is empty!!");
        }
    }

    public void swapHalves() {
        if (this.length() >= 2) {
            int newSize = this.length() / 2;
            Queue<T> aux = new Queue(newSize);

            for (int i = 0; i < newSize; i++) {
                aux.insert(this.delete());
            }
            while (!aux.isEmpty()) {
                this.insert(aux.delete());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue should have two elements");
        }
    }

    public void swapFourHalves() {
        if (length() >= 8 && length() % 4 == 0) {
            int q = length() / 4;
            Queue<T> aux = new Queue(2 * q);
            Queue<T> tmp = new Queue(q);

            for (int i = 0; i < 2 * q; i++) {
                aux.insert(this.delete());
            }

            for (int i = 0; i < q; i++) {
                tmp.insert(this.delete());
            }
            tmp.switchQ();
            while (!tmp.isEmpty()) {
                this.insert(tmp.delete());
            }
            this.moveNPositions(q);

            for (int i = 0; i < q; i++) {
                tmp.insert(aux.delete());
            }
            tmp.switchQ();
            while (!tmp.isEmpty()) {
                this.insert(tmp.delete());
            }
            while (!aux.isEmpty()) {
                this.insert(aux.delete());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue length must be a multiple of 4 and at least 8");
        }
    }

    public void switchThirdAndAnt() {
        if (this.length() >= 6) {
            int count = this.length();
            T third = null, ant = null;

            for (int i = 1; i <= count; i++) {
                if (i == 3) {
                    third = this.delete();
                } else if (i == count - 2) {
                    ant = this.delete();
                } else {
                    this.insert(this.delete());
                }
            }

            for (int i = 1; i <= count; i++) {
                if (i == 3) {
                    this.insert(ant);
                } else if (i == count - 2) {
                    this.insert(third);
                } else {
                    this.insert(this.delete());
                }
            }

        } else {
            JOptionPane.showMessageDialog(null, "Queue should have six elements");
        }
    }

    public void removePositionsMultiplesOfThree() {
        if (this.length() >= 3) {
            int count = this.length();

            for (int i = 1; i <= count; i++) {
                if (i % 3 == 0) {
                    this.delete();
                } else {
                    this.insert(this.delete());
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Queue should have three elements");
        }
    }

    public void insertTwoPositions(T obj1, T obj2, int pos1, int pos2) {
        int count = length() + 2;

        if (count <= array.length) {

            if (pos1 > 0 && pos1 % 2 == 0 && pos2 % 2 == 0 && pos1 < pos2 && pos2 <= count) {
                for (int i = 1; i <= count; i++) {
                    if (i == pos1) {
                        insert(obj1);
                    } else if (i == pos2) {
                        insert(obj2);
                    } else {
                        insert(delete());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Positions must be even, different and within the queue");
            }

        } else {
            JOptionPane.showMessageDialog(null, "Queue doesn't have space for two more elements");
        }
    }

}
