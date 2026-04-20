package StringTree;

public class Tree {
    Node root;
    public Tree() {
        root = null;
    }

    public Node insert(String value) {
        return (root == null)?(root = new Node(value)):insert(this.root, value);
    }
    private Node insert(Node root, String value) {
        try {
            if(contains(value)!=null) {
                throw new ValueExistsException(value);
            }else {
                if (value.compareTo(root.value) > 0) {
                    return (root.right != null) ? insert(root.right, value) : (root.right = new Node(value));
                } else {
                    return (root.left != null) ? insert(root.left, value) : (root.left = new Node(value));
                }
            }

        }catch(ValueExistsException e){
            System.err.println(e.getMassage());
        }
        return null;
    }
    public void display() {
        display(this.root);
        System.out.println();
    }

    private void display(Node root) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                System.out.print(root.value + " ");
                display(root.left);
                display(root.right);
            }
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
    }

    public void displayAsc() {
        displayAsc(this.root);
        System.out.println();
    }

    private void displayAsc(Node root) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                displayAsc(root.left);
                System.out.print(root.value + " ");
                displayAsc(root.right);
            }
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
    }

    public void displayDsc() {
        displayDsc(this.root);
        System.out.println();
    }

    private void displayDsc(Node root) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                displayDsc(root.right);
                System.out.print(root.value + " ");
                displayDsc(root.left);
            }
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
    }

    public String getMin() {
        return getMin(this.root);
    }

    public String getMin(Node root) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                if (root.left != null) {
                    return getMin(root.left);
                }
                return root.value;
            }
            return null;
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
        return null;
    }

    public String getMax() {
        return getMax(this.root);
    }

    public String getMax(Node root) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                if (root.right != null) {
                    return getMax(root.right);
                }
                return root.value;
            }
            return null;
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
        return null;
    }

    public Node contains(String value) {
        return contains(this.root, value);
    }

    private Node contains(Node root, String value) {
        try {
            if(this.root==null){
                throw new TreeIsEmptyException("Empty");
            }
            if (root != null) {
                if (root.value.equals(value)) {
                    return root;
                }
                if (root.value.compareTo(value) < 0) {
                    return contains(root.right, value);
                } else {
                    return contains(root.left, value);
                }
            }
            return null;
        }catch(TreeIsEmptyException e){
            System.err.println(e.getMessage());
        }
        return null;
    }

    public void deleteNode(String value) {

           try {
               if(this.root==null){
                   throw new TreeIsEmptyException("Empty");
               }
               if (contains(value) == null) {
                   throw new ValueDoesntExistException(value);
               }
               root = deleteRecursive(root, value);
           } catch (ValueDoesntExistException e) {
               System.err.println(e.getMessage());
           }catch(TreeIsEmptyException e){
               System.err.println(e.getMessage());
           }
    }
    private Node deleteRecursive(Node current, String value) {
        if (current == null) {
            return current;
        }

        if (value.compareTo(current.value) < 0) {
            current.left = deleteRecursive(current.left, value);
        } else if (value.compareTo(current.value) > 0) {
            current.right = deleteRecursive(current.right, value);
        } else {

            if (current.left == null && current.right == null) {
                current = null;
            }


            else if (current.left == null) {
                current = current.right;
            } else if (current.right == null) {
                current = current.left;
            }


            else {
                Node successor = findSuccessor(current.right);
                current.value = successor.value;
                current.right = deleteRecursive(current.right, successor.value);
            }
        }

        return current;
    }

    private Node findSuccessor(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
}



