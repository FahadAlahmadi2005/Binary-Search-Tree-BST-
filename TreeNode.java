/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package algorithms1;

/**
 *
 * @author fhad4
 * @param <E>
 */
public class TreeNode <E extends Comparable<E>>{
    
    E data;
    TreeNode Right = null;
    TreeNode Left = null;
    
    TreeNode(E data){
        
        this.data = data;
    }
}
