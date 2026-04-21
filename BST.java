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
public class BST <E>{
    
    TreeNode Root = null;
    int count = 0;
    
    public boolean empty(){
        
        return Root == null;
    }
    
    public void insert(E data){
        
       Root = insert(Root, data);
       count++;
    }
   
    private TreeNode insert(TreeNode node, E data){
        
        if(node == null){
            
             node = new TreeNode((Comparable)data);
        }else{
            
            if(node.data.compareTo(data) > 0){
            
                node.Left = insert(node.Left, data);
            }else{
                
                node.Right = insert(node.Right, data);
            }
        }
        
        return node;
    }

    public void delete(E data){
        
       delete(Root, data);
    }
    
    private TreeNode delete(TreeNode node, E data){
        
        if(node == null){
            
            System.out.println("Data not found!");
            return null;
        }
        
        if(node.data.compareTo(data) > 0){
            
            node.Left = delete(node.Left, data);
        }else if(node.data.compareTo(data) < 0){
            
            node.Right = delete(node.Right, data);
        }else{
            
            if(node.Left == null && node.Right == null){  
                
               count--; 
               node = null;
               return node;
            }else if(node.Right == null){
                
                return node.Left;
            }else if(node.Left == null){
                
                return node.Right;
            }else{
                
                TreeNode successor = findMin(node.Right);
                node.data = successor.data;
                node.Right = delete(node.Right, (E)successor.data);
            }
        }
        
        return node;
    }
    
    public void findMax(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        System.out.println(findMax(Root).data);
    }
    
    private TreeNode findMax(TreeNode node){

        if(node.Right == null){
            
            return node;
        }else{
            
             return findMax(node.Right);
        }
    }
    
    public void findMin(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        System.out.println(findMin(Root).data);
    }
    
    private TreeNode findMin(TreeNode node){
     
        if(node.Left == null){
            
            return node;
        }else{
            
            return findMin(node.Left);
        }
    }
    
    public void displayRoot(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        System.out.println(Root.data);
    }
    
    public void displayAllDegree0(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
        }
        
        displayAllDegree0(Root);
    }
    
    private void displayAllDegree0(TreeNode node){
        
        if(node == null){

            return;
        }
        
        if(node.Left == null && node.Right == null){
            
            System.out.println(node.data);
        }
        
            displayAllDegree0(node.Left);
            displayAllDegree0(node.Right);
    }
    
    public void displayAllDegree1(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
        }
        
        displayAllDegree1(Root);
    }
    
    private void displayAllDegree1(TreeNode node){
        
        if(node == null){

            return;
        }
        
        if((node.Left == null && node.Right != null) || (node.Left != null && node.Right == null)){
            
            System.out.println(node.data);
        }
        
            displayAllDegree1(node.Left);
            displayAllDegree1(node.Right);
    }
    
        public void displayAllDegree2(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
        }
        
        displayAllDegree2(Root);
    }
    
    private void displayAllDegree2(TreeNode node){
        
        if(node == null){

            return;
        }
        
        if(node.Left != null && node.Right != null){
            
            System.out.println(node.data);
        }
        
            displayAllDegree2(node.Left);
            displayAllDegree2(node.Right);
    }
    
    public void displayNumberOfLeavesNode(){
        
        if(empty()){
            
            System.out.println("The list is empty!");
            return;
        }
        
        System.out.println("The number of leaves nodes is " + displayNumberOfLeavesNode(Root));
    }
    
    private int displayNumberOfLeavesNode(TreeNode node){
        
        if(node == null){
            
            return 0;
        }
        
        if(node.Left == null && node.Right == null){
           
            return 1;
        }
        
        return displayNumberOfLeavesNode(node.Left) + displayNumberOfLeavesNode(node.Right);
    }
    
     public void displayNumberOfNeitherNode(){
        
        if(empty()){
            
            System.out.println("The list is empty!");
            return;
        }
        
        System.out.println("The number of neither nodes is " + displayNumberOfNeitherNode(Root));
    }
    
    private int displayNumberOfNeitherNode(TreeNode node){
        
        if(node == null){
            
            return 0;
        }
        
        if((node.Left == null && node.Right != null) || (node.Left == null && node.Right != null)){
           
            return 1 + displayNumberOfFullNode(node.Left) + displayNumberOfFullNode(node.Right);
        }
        
        return displayNumberOfNeitherNode(node.Left) + displayNumberOfNeitherNode(node.Right);
    }
    
    public void displayNumberOfFullNode(){
        
        if(empty()){
            
            System.out.println("The list is empty!");
            return;
        }
        
        System.out.println("The number of full nodes is " + displayNumberOfFullNode(Root));
    }
    
    private int displayNumberOfFullNode(TreeNode node){
        
        if(node == null){
            
            return 0;
        }
        
        if(node.Left != null && node.Right != null){
           
            return 1 + displayNumberOfFullNode(node.Left) + displayNumberOfFullNode(node.Right);
        }
        
        return displayNumberOfFullNode(node.Left) + displayNumberOfFullNode(node.Right);
    }
    
    public void displayDegreeNode(E data){
        
        if (empty()){
            
            System.out.println("The tree is empty!");
            return;
        }

        TreeNode cur = findNode(Root, data);

        if (cur == null){
            
            System.out.println("Node not found!");
            return;
        }

        int degree = 0;

        if (cur.Left != null)
            degree++;
        if (cur.Right != null)
            degree++;

        System.out.printf("The node %d is from the degree %d\n", data, degree);
    }

    private TreeNode findNode(TreeNode node, E data){
        if (node == null){
            
            return null;
        }

        if (node.data.equals(data)){
            
            return node;
        }

        TreeNode left = findNode(node.Left, data);
        if (left != null){
            
            return left;
        }

        return findNode(node.Right, data);
    }
    
    public void displayBST_fullTree(){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(fullTree(Root)){
            
            System.out.println("The tree is a full tree.");
        }else{
            
            System.out.println("The tree is not a full tree!");
        }
    }
    
    private boolean fullTree(TreeNode node){
        
        if(node == null){
            
            return true;
        }
        
        if(node.Left == null && node.Right == null){
            
            return true;
        }
        
        if(node.Left != null && node.Right != null){
            
           return fullTree(node.Left) && fullTree(node.Right); 
        }
        
        return false;
    }
    
    public void search(E data){
        
        search(Root, data);
    }
    
    private TreeNode search(TreeNode node, E data){
        
        if(empty()){
            
            System.out.println("The tree is Empty!");
            return null;
        }
        
        if(node == null){
            
            System.out.println("The data was not found in the tree!");
            return null;
        }
        
        if(node.data.equals(data)){
            
            System.out.println("The data " + data + " exists in the tree.");
            return null;
        }
        
        if(node.data.compareTo(data) > 0){
            
           return search(node.Left, data);
        }else{
            
           return search(node.Right, data);
        }
    }
    
    public void preOrderLR(){
        
        preOrderLR(Root);
    }
    
    private void preOrderLR(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              System.out.println(node.data);
              preOrderLR(node.Left);
              preOrderLR(node.Right);
        }
    }
    
     public void preOrderRL(){
        
        preOrderRL(Root);
    }
    
    private void preOrderRL(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              System.out.println(node.data);
              preOrderRL(node.Right);
              preOrderRL(node.Left);
        }
    }
    
     public void inOrderLR(){
        
        inOrderLR(Root);
    }
    
    private void inOrderLR(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              inOrderLR(node.Left);
              System.out.println(node.data);
              inOrderLR(node.Right);
        }
    }
    
    public void inOrderRL(){
        
        inOrderRL(Root);
    }
    
    private void inOrderRL(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              inOrderRL(node.Right);
              System.out.println(node.data);
              inOrderRL(node.Left);
        }
    }
    
        public void postOrderLR(){
        
        postOrderLR(Root);
    }
    
    private void postOrderLR(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              postOrderLR(node.Left);
              postOrderLR(node.Right);
              System.out.println(node.data);
        }
    }
    
    public void postOrderRL(){
        
        postOrderRL(Root);
    }
    
    private void postOrderRL(TreeNode node){
        
        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        if(node != null){
            
              postOrderRL(node.Right);
              postOrderRL(node.Left);
              System.out.println(node.data);
        }
    }
    
    public void size(){
        
        System.out.printf("The number of nodes in the tree is %d\n", count);
    }
    
    public void sizeLeft(){
        
        System.out.println("The number of nodes in the left tree is " + sizeLeft(Root.Left) );
    }
    
    private int sizeLeft(TreeNode node){
        
        if(node == null){
            
            return 0;
        }
        
        return 1 + sizeLeft(node.Left) + sizeLeft(node.Right);
    }
    
     public void sizeRight(){
        
        System.out.println("The number of nodes in the left tree is " + sizeRight(Root.Right) );
    }
    
    private int sizeRight(TreeNode node){
        
        if(node == null){
            
            return 0;
        }
        
        return 1 + sizeLeft(node.Left) + sizeLeft(node.Right);
    }

    
    public void numberOfEdges(){
        
        System.out.printf("The number of edges is %d\n", count-1);
    }
    
    public void levelOrderLR(){
        
        levelOrderLR(Root);
    }
    
    private void levelOrderLR(TreeNode node){

        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        Queue<TreeNode> queue = new Queue<>();
        queue.treeEnqueue(node);
       
        while(!queue.empty()){
            
            TreeNode cur = queue.treeDequeue();
            
            System.out.println(cur.data);
            
            if(cur.Left != null){
                
                queue.treeEnqueue(cur.Left);
            }
            
            if(cur.Right != null){
                
                queue.treeEnqueue(cur.Right);
            }
        }
    }
    
        public void levelOrderRL(){
        
        levelOrderRL(Root);
    }
    
    private void levelOrderRL(TreeNode node){

        if(empty()){
            
            System.out.println("The tree is empty!");
            return;
        }
        
        Queue<TreeNode> queue = new Queue<>();
        queue.treeEnqueue(node);
       
        while(!queue.empty()){
            
            TreeNode cur = queue.treeDequeue();
            
            System.out.println(cur.data);
            
            if(cur.Right != null){
                
                queue.treeEnqueue(cur.Right);
            }
            
            if(cur.Left != null){
                
                queue.treeEnqueue(cur.Left);
            } 
        }
    }
    
    public void displayIsBST_BalancedTree(){
    
            if(empty()){

                System.out.println("The tree is empty!");
                return;
            }

            if(isBalanced(Root)){

                System.out.println("The tree is a balanced tree.");
            }else{

                System.out.println("The tree is not a balanced tree!");
            }
        }

        private boolean isBalanced(TreeNode node){

            return checkHeight(node) != -1;
        }

        private int checkHeight(TreeNode node){

            if(node == null){

                return 0;
            }

            int leftHeight = checkHeight(node.Left);
            if(leftHeight == -1){

                return -1;
            }

            int rightHeight = checkHeight(node.Right);
            if(rightHeight == -1){

                return -1;  
            }

            int heightDiff = Math.abs(leftHeight - rightHeight);
            if(heightDiff > 1){

                return -1;  
            }

            return Math.max(leftHeight, rightHeight) + 1;
        }
        
        public void displayIsBST_PerfectTree(){
    
            if(empty()){

                System.out.println("The tree is empty!");
                return;
            }

            if(isPerfectTree(Root)){

                System.out.println("The tree is a perfect tree.");
            }else{

                System.out.println("The tree is not a perfect tree!");
            }
        }

        private boolean isPerfectTree(TreeNode node){

            int depth = getDepth(node);
            return isPerfectTree(node, depth, 0);
        }

        private boolean isPerfectTree(TreeNode node, int depth, int level){

            if(node == null){

                return true;
            }

            if(node.Left == null && node.Right == null){

                return (depth == level);
            }

            if(node.Left == null || node.Right == null){

                return false;
            }

            return isPerfectTree(node.Left, depth, level + 1) && 
                   isPerfectTree(node.Right, depth, level + 1);
        }

        private int getDepth(TreeNode node){

            if(node == null){

                return 0;
            }

            return 1 + getDepth(node.Left);
        }

        public void mirror(){

            if(empty()){

                System.out.println("The tree is empty!");
                return;
            }

            mirror(Root);
            System.out.println("The tree has been mirrored.");
        }

        private void mirror(TreeNode node){

            if(node == null){

                return;
            }

            TreeNode temp = node.Left;
            node.Left = node.Right;
            node.Right = temp;

            mirror(node.Left);
            mirror(node.Right);
        }
}
