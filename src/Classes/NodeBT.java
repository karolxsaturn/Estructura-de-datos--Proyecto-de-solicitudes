/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Karla
 * @param <T>
 */
public class NodeBT <T> {
    //Atributes
    private T data;
    private NodeBT left;
    private NodeBT right;
    
    //Constructors
    public NodeBT(T data){        
        this.data = data;
        this.left = null;
        this.right = null;                
    }
    
    //Getters and setters
    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public NodeBT getLeft() {
        return left;
    }

    public void setLeft(NodeBT left) {
        this.left = left;
    }

    public NodeBT getRight() {
        return right;
    }

    public void setRight(NodeBT right) {
        this.right = right;
    }
    
    public void showNode(DefaultTableModel oModel){        
        oModel.addColumn(" ");
        int col = oModel.getColumnCount()-1;
        oModel.setValueAt(data, 0, col);
    }
    
}
