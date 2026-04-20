package StringTree;

public class Main {
    public static void main(String[] args) {

        Tree tree=new Tree();
        tree.insert("Tomasz");
        tree.insert("Antek");
        tree.insert("Tobiasz");
        tree.insert("Paulina");
        tree.insert("Ezykiel");
        tree.insert("Oliwia");
        tree.insert("Malgorzata");
        tree.insert("Marcin");

        tree.display();
        tree.displayAsc();
        tree.displayDsc();

        System.out.println("Minimalna wartość: " + tree.getMin());
        System.out.println("Maksymalna wartość: " + tree.getMax());

        System.out.println((tree.contains("Marcin") != null)?"ok":"brak");
        System.out.println((tree.contains("Robert") != null)?"ok":"brak");

        tree.deleteNode("Marcin");
        tree.display();
        tree.insert("Tomasz");
        tree.deleteNode("Maria");

        Tree testTree = new Tree();
        testTree.display();
        testTree.displayAsc();
        testTree.displayDsc();
        testTree.getMin();
        testTree.getMax();
        testTree.contains("Maks");
        testTree.deleteNode("Maks");

    }
}

