package cs1501_p1;

import static java.lang.Math.max;

public class BST<T extends Comparable <T>> implements BST_Inter <T> {

    BTNode<T> root; //

    public BST(){
        this.root = null; // root currently empty
    }


    @Override
    public void put(T key) {
        if(key == null){
            return; // if the user input is empty then return nothing
        }

        if(root == null){ // if the tree is empty
            BTNode<T> newNode = new BTNode<T>(key); // we create a node then insert the key in that node
            root = newNode; // we assign the node to root since it is the first added key
        }
        else{
            BTNode<T> current = root; // creating a pointer to go through each node
            while(current != null){ // go through each node to compare until the end of the tree
                if(current.getKey().compareTo(key) > 0){ // we check the condition, and if the current key is greater than new added key, we go to left of it
                    if(current.getLeft() == null){ // and we don't override, we find new empty spot to put the node that stores the key
                        BTNode<T> newNode = new BTNode<T>(key); // we create a node then store the key in it
                        current.setLeft(newNode); // left of current is the new node
                        break;
                    }
                    current = current.getLeft(); // continue looking for empty spot and set current
                    // to the left of previous current.
                }
                else if(current.getKey().compareTo(key) < 0){ // go right
                    if(current.getRight() == null){ // find the empty spot
                        BTNode<T> newNode = new BTNode<T>(key); // create the node and store the key in it
                        current.setRight(newNode); // right of current is the new node
                        break;
                    }
                    current = current.getRight(); // continue looking for empty spot and set the current to the left child
                }
                else{
                    break;
                }
            }
        }
    }

    @Override
    public boolean contains(T key) {
        if(root == null){
            return false; // there is nothing to look for if the tree is empty
        }
        else{
            BTNode<T> current = root; // create a pointer
            while(current != null){ // loop till the end
                if(current.getKey().compareTo(key) == 0){ // if the pointer matches the key, then return true
                    return true;
                }
                else if(current.getKey().compareTo(key) > 0){ // if the key is less than the pointer, then we go to left nodes
                    current = current.getLeft();
                }
                else{
                    current = current.getRight(); // if it is greater than we go to the right to compare
                }
            }
            return false; // if not found in the tree, then return false
        }
    }

    @Override
    public void delete(T key) {
        if(root == null){
            return; // if there is nothing to delete or if the tree is empty
        }
        else{
            BTNode<T> current = root; // create a pointer and set it to root
            BTNode<T> parent = null; // parent is null at the beginning because we will be assigning new current as parent after each traversal to left and right
            while(current != null) {
                if (current.getKey().compareTo(key) == 0) { // if we find the match or if we find the key to delete
                    if (current.getRight() == null && current.getLeft() == null) { // and if that key is the leaf or child
                        if (parent == null) { // and if that child or leaf is the root then
                            root = null; // set the root to null, and remove that key
                            break;
                        } else if (parent.getRight() == current) {  // or if the right child of parent is leaf then
                            parent.setRight(null); // we set the right side of parent null deleting the leaf
                            break; // we end the program
                        } else {
                            parent.setLeft(null); // else if the key is the left child of parent then we set it to null
                            break;
                        }
                    }
                    // parent with one child to delete
                 else if ((current.getRight() == null && current.getLeft() != null) || (current.getLeft() == null && current.getRight() != null)) {
                    if (parent == null) { // let's say if it is the root that has only one child
                        if (current.getLeft() != null) { // if it is the left child and we need to remove the node,
                            root = current.getLeft(); // we can set the root to the left child of root
                            break;
                        } else {
                            root = current.getRight(); // or if it has right one child then we can set that to root
                            break;
                        }
                    } else if (current.getLeft() != null) { // if the parent child is on the left side or what i meant to say is if we are deleting a parent and its child is on the left side
                        if (parent.getLeft() == current) { // if the parent of the parent we can say or of the key we are removing parent left is the key we are removing
                            parent.setLeft(current.getLeft()); // then we replace that parent with one child moving child to that parent place
                            break;
                        } else {
                            parent.setRight(current.getLeft()); // if the parent is right of its parent then, we set that or replace that with the deletion parent left.
                            break;
                        }
                    }
                    else{ // if the parent right side has child then we do the same down below assigning the parent to its child
                        if(parent.getLeft() == current){
                            parent.setLeft(current.getRight());
                            break;
                        }
                        else{
                            parent.setRight(current.getRight());
                            break;
                        }
                    }

                }
                 // now need to implement parent with both child
                    else{
                        BTNode<T> succ = current.getRight(); // we create a pointer and assign it to the right subtree of current
                        BTNode<T> succPar = current;
                        while(succ.getLeft() != null){
                            succPar = succ;
                            succ = succ.getLeft();// we start the pointer at right side and not set
                            // the pointer to current because our successor must be bigger than the current key
                            // so if we start at current then our successor value will be less than current so
                            // to find smaller value bigger than current, we start at the right subtree and find the smallest value of right subtree.
                        }
                        if(succPar == current){ // if the right side or succ does not have any value smaller than itself
                            // or what I mean is if we never go inside the while loop, and the succParent remains same
                            if(parent == null){ // and if the current or succPar parent is null that makes the current root
                                root = succ; // so we assign that succ to root.

                            }
                            else if(parent.getLeft() == current){ // if we want to remove the left side parent
                                parent.setLeft(succ); // we set the parent left to succ (replacing the node with its successor
                            }
                            else{ // if it is in right side of parent
                                parent.setRight(succ); // replace it with its successor.

                            }
                            succ.setLeft(current.getLeft()); // so now the new current or replacement left side preserves the left side instead of dropping it
                            break;
                        }

                        else { // if succPar is not current meaning if we go deep down to the leaf to find the successor
                            succPar.setLeft(succ.getRight());  // sets the leaf or succ we got to null because succ.right is null

                            succ.setRight(current.getRight()); // sets succ that is in the position of current now right side points to previous current right

                            if(parent == null){
                                root = succ;
                            }
                            else if(parent.getLeft() == current){
                                parent.setLeft(succ);
                            }
                            else{
                                parent.setRight(succ);
                            }
                            succ.setLeft(current.getLeft());
                            break;
                        }
                    }

            }
                // keep searching
                else if(current.getKey().compareTo(key) > 0){
                    parent = current;
                    current = current.getLeft();
                }
                else{
                    parent = current;
                    current = current.getRight();
                }

            }
        }

    }

    @Override
    public int height() {
        BTNode<T> node = root;
        return heightHelper(node); // start with root
        // return the final height from the height helper
    }

    private int heightHelper(BTNode<T> node){
        int height;
        if(node == null){ // base case is if we hit the null or get to the leaf of the tree, whose left and right are null,
            // that means we hit the root.
            return 0; // we return 0 once we know its left or right side is null.
            // if we don't hit the base case, we have to go inside the else clause
        }
        else{
            int leftHeight = heightHelper(node.getLeft()); // and now we go through the left subtree until we get to the leaf of it
            // and once we get to the leaf, we assign left height to 0, then we move to second recursive call
            int rightHeight = heightHelper(node.getRight()); // then we check that node right side, and we go until we hit the leaf or null
            // then once we hit the base case, we assign height to 0, return 0,

            height = 1 + max(leftHeight, rightHeight); // and finally we get back here, and get the height
            // and we after it fully finishes computing the left side first, it returns back up to the root
            // and then does the right side, then after it returns to the original node or root, and computes its own height
        }
        return height; // and we return the final height which will be returned in main method
        }


    @Override
    public boolean isBalanced() {
        BTNode<T> node = root;
        return isBalancedHelper(node) != -1; // if it returns the actual height of the tree than the tree is balanced
        // or else it is unbalanced
    }

    private int isBalancedHelper(BTNode<T> node){
        int height;
        int heightDiff;
        if(node == null){ // base case
            return 0;
        }
        else{
            int leftHeight = isBalancedHelper(node.getLeft());
            if(leftHeight == -1){// so if the left subtree is found unbalanced like when checking the condition (heightDiff > 1)
                // we exit the program here
                return -1;
            }
            int rightHeight = isBalancedHelper(node.getRight());
            if(rightHeight == -1){
                return -1;
            }
            height = 1 + max(leftHeight, rightHeight);
            heightDiff = Math.abs(leftHeight - rightHeight);
            if(heightDiff > 1){
                return -1; // if the height difference is greater than 1 than it is unbalanced
            }
            else{
                return height; // if it goes through all the checks are reaches the node then we just return height and
                // it means the tree is balanced
            }
        }
    }

    @Override
    public String inOrderTraversal() {
        StringBuilder sb = new StringBuilder();
        inOrderHelper(root, sb);
        return sb.toString();
    }

    private void inOrderHelper(BTNode<T> node, StringBuilder sb){
        if(node == null){ // base case
            return;
        }
        inOrderHelper(node.getLeft(), sb); // this call will visit the left side of the node root
        // goes down till leaf, then comes back visiting each node but before getting their value,
        // we add ":" if sb already has something in it
        if(sb.length() > 0){
            sb.append(':');
        }
        sb.append(node.getKey()); // then appends the value on the way back up (in order)
        inOrderHelper(node.getRight(), sb); // then visits the right side of the tree until it gets past to the leaf

    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        serializerHelper(root, sb);
        return sb.toString();
    }
    private void serializerHelper(BTNode<T> node, StringBuilder sb){
        if(node == null){
            return;
        }
        if(sb.length() > 0){
            sb.append(",");
        }
        if(node == root){ // prints the root value at the very start
            sb.append("R(" + node.getKey() + ")");
        }
        // it is a leaf node since both child are null
        else if(node.getLeft() == null && node.getRight() == null){
            sb.append("L(" + node.getKey() + ")"); // append the key and return because leaf node have no children to serialize
            return;
        }
        // it is a middle node mean neither root, nor leaf, has at least one child
        else{
            sb.append("I(" + node.getKey() + ")"); // append the key, label it as I and continue the serialize
        }

        // so if the left side of the parent node is null and right has child, then we append left side as X(null)
        // and go to the right side with recursion call
        if(node.getLeft() == null && node.getRight()!= null){
            sb.append(",X(NULL)");
            serializerHelper(node.getRight(), sb);
        }
        // same idea if the right child is null
        else if(node.getRight() == null && node.getLeft()!= null) {
            serializerHelper(node.getLeft(), sb);
            sb.append(",X(NULL)");
        }
        // or if both child is not null or the parent has both child then we do both recursion call.
        else{
            serializerHelper(node.getLeft(), sb);
            serializerHelper(node.getRight(), sb);
        }
    }

    @Override
    public BST_Inter<T> reverse() {
        BST<T> rev = new BST<>(); // creates a new bst object that will store the reverse nodes
        rev.root = reverseHelper(this.root);
        return rev;
    }
    private BTNode<T> reverseHelper(BTNode<T> node){
        if(node == null){ // base case is if node is null then we have hit the end, no more nodes to copy
            // return null so the new tree also has a null
            return null;
        }
        BTNode<T> newNode = new BTNode<>(node.getKey()); // creates a new node with same key (deep copy)
        newNode.setLeft(reverseHelper(node.getRight())); // sets left to right
        newNode.setRight(reverseHelper(node.getLeft())); // sets right to left

        return newNode;// returns the node with its new place after swapping left and right

    }
}