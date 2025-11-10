package implementaciones;

public class BinarySearchTreeTest {
    public static void main(String[] args) {
        BinarySearchTree<Integer> arbol = new BinarySearchTree<>();

        System.out.println("Insertando nodos...");
        arbol.insert(8);
        arbol.insert(2);
        arbol.insert(9);
        arbol.insert(1);
        arbol.insert(4);
        arbol.insert(11);

        System.out.println("Árbol en orden: " + arbol.toStringInOrder());
        System.out.println("Altura del árbol: " + arbol.getHeight());
        System.out.println("Número de nodos: " + arbol.getNumberNodes());

        System.out.println("\nEliminando el nodo 2...");
        arbol.remove(2);
        System.out.println("Árbol en orden: " + arbol.toStringInOrder());
        System.out.println("Altura actual: " + arbol.getHeight());
        System.out.println("Número de nodos: " + arbol.getNumberNodes());

        System.out.println("\nEliminando el nodo raíz (8)...");
        arbol.remove(8);
        System.out.println("Árbol en orden: " + arbol.toStringInOrder());
        System.out.println("Altura actual: " + arbol.getHeight());
        System.out.println("Número de nodos: " + arbol.getNumberNodes());
    }
}

