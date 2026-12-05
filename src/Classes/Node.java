/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Karol
 */
//Karol Elisa Pastrana Gutiérrez
public class Node <T> {
    //Areibutes    
    private T data;
    private Node link;
    
    //Constructors
    public Node (T data){
        this.data = data;
        this.link = null;
    }
    
    //Methods get and set
    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node getLink() {
        return link;
    }

    public void setLink(Node link) {
        this.link = link;
    }
    
}
