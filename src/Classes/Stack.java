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

//KAROL ELISA PASTRANA GUTIÉRREZ
public class Stack<T> {

    //attributes
    private T[] array;
    private int top;

    //constructors
    public Stack(int size) {
        array = (T[]) new Object[size];
        top = -1;
    }
    
    //getter and setters
    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }

    public int getTop() {
        return top;
    }

    public void setTop(int top) {
        this.top = top;
    }
    
    //methods
    public boolean isFull(){
        if (top == array.length-1) 
            return true;
         else
            return false;
    }
    
    public boolean isEmpty(){
        if (top == -1) 
            return true;
        else
            return false;
    }
    
    public void push (T obj){
        if (!isFull()){
            array[++top]=obj;
        } else{
            System.out.println("STACK IS FULL!!");
        }
    }
    
    public T pop(){
        T ret = null;
        if (!isEmpty()) {
            ret = array[top--];
        }else {
            System.out.println("STACK IS EMPTY!!");
        }
        return ret;
    }
    
    public void reverse (){
        if (this.top+1>1) {
            Stack <T> sAux1 = new Stack(this.top+1);
            Stack <T> sAux2 = new Stack(this.top+1);
            
            //original al 1er aux
            while(!this.isEmpty()){
                sAux1.push(this.pop());
            }
            //del 1er aux al 2do
            while (!sAux1.isEmpty()){
                sAux2.push(sAux1.pop());
            }
            //del 2do al original ya invertido
            while (!sAux2.isEmpty()){
                this.push(sAux2.pop());
            }
        } else {
            JOptionPane.showMessageDialog(null, "The stack needs at least 2 elements");
        }
    }
    
    public void swicthSecAndPenult(){
        if (this.top+1>4) {
            T last, penult, second;
            
            last = this.pop();
            penult = this.pop();
            
            Stack <T> aux = new Stack ((this.top+1)-2);
            
            while (!aux.isFull())
                aux.push(this.pop());
            
            second = this.pop();
            
            this.push(penult);
            
            while (!aux.isEmpty())
                this.push(aux.pop());
            
            this.push(second);
            this.push(last);
            
        } else {
            JOptionPane.showMessageDialog(null, "The stack needs at least 4 elements");
        }
        
    }
    
    public void insertElementAtPosition(int pos, T elem){
        //validar si la plia no esta llena
        if (!this.isFull()) {
            if (pos>0&&pos<=this.top+1||pos==this.top+2) {
                //guardar los elementos en un auxiliar para agregar el nuevo elemento
                Stack <T> aux = new Stack(this.top+1-(pos-1));
                
                while(!aux.isFull())
                    aux.push(this.pop());//entran los elementos al auxiliar
                
                this.push(elem);
                
                while(!aux.isEmpty())
                    this.push(aux.pop());
            } else{
                 JOptionPane.showMessageDialog(null, "Position doesn't exist");
            }
        } else {
             JOptionPane.showMessageDialog(null, "There isn't enough space in the stack");
        }
    }
    
    public void deleteElementAtPosition(int pos){
        //validar si la plia no esta llena
            if (pos>0&&pos<=this.top+1) {
                //guardar los elementos en un auxiliar para agregar el nuevo elemento
                Stack <T> aux = new Stack(this.top+1-(pos));
                
                while(!aux.isFull())
                    aux.push(this.pop());//entran los elementos al auxiliar
                
                this.pop();
                
                while(!aux.isEmpty())
                    this.push(aux.pop());
            } else{
                 JOptionPane.showMessageDialog(null, "Position doesn't exist");
            }
    }
    
    public T showTop(){
        T aux=null;
        if (!isEmpty()) {
            aux = this.pop();
            push(aux);
        }else {
            JOptionPane.showMessageDialog(null, "Stack is empty");
        }
        return aux;
    }
    
    public T popBottom(){
         T auxV= null;
        if (!isEmpty()){
        Stack <T> aux = new Stack (this.top);
        
        while(!aux.isFull())
            aux.push(this.pop());
        
        auxV = this.pop();
        
        while(!aux.isEmpty())
            this.push(aux.pop());
        
        return auxV;
        } else {
            JOptionPane.showMessageDialog(null, "Stack is empty");
            return auxV;
        }
    }
    
   public void nMayor() {
        if (!isEmpty()) {
            Stack<T> Aux = new Stack(this.top + 1);
            T elem;
            int mayor;
            String pos;
            int i;

            // primer elemento (el de arriba)
            i = this.top + 1;
            elem = this.pop();
            mayor = (Integer) elem;
            pos = "" + i;
            Aux.push(elem);

            // resto de los elementos
            while (!this.isEmpty()) {
                i = this.top + 1;
                elem = this.pop();

                if ((Integer) elem > mayor) {
                    mayor = (Integer) elem;
                    pos = "" + i;
                } else if ((Integer) elem == mayor) {
                    pos = pos + ", " + i;
                }
                Aux.push(elem);
            }

            // regresar los elementos a la pila
            while (!Aux.isEmpty()) {
                this.push(Aux.pop());
            }

            JOptionPane.showMessageDialog(null, "Mayor: " + mayor + "\nPosition(s): " + pos);
        } else {
            JOptionPane.showMessageDialog(null, "Stack is empty");
        }
    }
           
           
}
