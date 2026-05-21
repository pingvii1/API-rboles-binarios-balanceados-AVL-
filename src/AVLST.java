/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pingvii
 */
public class AVLST<Key extends Comparable<Key>, Value> {

    // Clase interna para representar cada nodo del árbol
    private class Node {

        private Key key;           // Clave
        private Value val;         // Valor
        private Node izq, der;  // Enlaces a los hijos izquierdo y derecho
        private int altura;        // Altura del subárbol con raíz en este nodo

        public Node(Key key, Value val, int altura) {
            this.key = key;
            this.val = val;
            this.altura = altura;
        }
    }

    private Node root; // Raíz del árbol AVL

    // === METODOS AUXILIARES DE ALTURA Y BALANCE ===
    private int height(Node x) {
        if (x == null) {
            return -1;
        }
        return x.altura;
    }

    private int getBalance(Node x) {
        if (x == null) {
            return 0;
        }
        return height(x.izq) - height(x.der);
    }

    private void updateHeight(Node x) {
        x.altura = 1 + Math.max(height(x.izq), height(x.der));
    }

    // === METODOS DE ROTACIÓN ===
    // 1. Rotacion simple a la derecha (Caso Izquierda-Izquierda)
    private Node rotateRight(Node y) {
        Node x = y.izq;
        Node T2 = x.der;

        // Se realiza la rotacion
        x.der = y;
        y.izq = T2;

        // Se actualizan las alturas (primero el que quedd abajo)
        updateHeight(y);
        updateHeight(x);

        // Devuelve la nueva raiz del subarbol
        return x;
    }

    // 2. Rotacion simple a la izquierda (Caso Derecha-Derecha)
    private Node rotateLeft(Node x) {
        Node y = x.der;
        Node T2 = y.izq;

        // Se realiza la rotacion
        y.izq = x;
        x.der = T2;

        // Se actualizan las alturas
        updateHeight(x);
        updateHeight(y);

        // Devuelve la nueva raiz del subarbol
        return y;
    }

    // === METODO DE INSERCION Y BALANCEO ===
    public void put(Key key, Value val) {
        if (key == null) {
            throw new IllegalArgumentException("La clave no puede ser null");
        }
        if (val == null) {
            // En el API de Tablas de Simbolos, asociar null significa borrar
            // delete(key); 
            return;
        }
        root = put(root, key, val);
    }

    private Node put(Node node, Key key, Value val) {
        // 1. Insercion estandar de un arbol BST
        if (node == null) {
            return new Node(key, val, 0);
        }

        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.izq = put(node.izq, key, val);
        } else if (cmp > 0) {
            node.der = put(node.der, key, val);
        } else {
            node.val = val; // Si la clave ya existe, se actualiza el valor
            return node;
        }

        // 2. Actualizar la altura de este nodo ancestro
        updateHeight(node);

        // 3. Obtener el factor de balance para verificar si se desbalanceo
        int balance = getBalance(node);

        // === VERIFICACIÓN DE LOS 4 CASOS DE ROTACIÓN ===
        // Caso 1: Rotacion simple a la derecha (Izquierda-Izquierda)
        if (balance > 1 && key.compareTo(node.izq.key) < 0) {
            return rotateRight(node);
        }

        // Caso 2: Rotacion simple a la izquierda (Derecha-Derecha)
        if (balance < -1 && key.compareTo(node.der.key) > 0) {
            return rotateLeft(node);
        }

        // Caso 3: Rotacion doble Izquierda-Derecha (Interna a izquierda e interna a derecha)
        if (balance > 1 && key.compareTo(node.izq.key) > 0) {
            node.izq = rotateLeft(node.izq); // Rotación simple al hijo
            return rotateRight(node);          // Rotación simple al padre
        }

        // Caso 4: Rotacion doble Derecha-Izquierda (Interna a derecha e interna a izquierda)
        if (balance < -1 && key.compareTo(node.der.key) < 0) {
            node.der = rotateRight(node.der); // Rotación simple al hijo
            return rotateLeft(node);             // Rotación simple al padre
        }

        return node; // Devuelve el nodo (sin cambios si ya estaba balanceado)
    }

// === METODOS COMPLEMENTARIOS DE LA TABLA DE SIMBOLOS ---
    public Value get(Key key) {
        if (key == null) {
            throw new IllegalArgumentException("La clave no puede ser null");
        }
        return get(root, key);
    }

    private Value get(Node x, Key key) {
        if (x == null) {
            return null;
        }
        int cmp = key.compareTo(x.key);
        if (cmp < 0) {
            return get(x.izq, key);
        } else if (cmp > 0) {
            return get(x.der, key);
        } else {
            return x.val;
        }
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return size(root);
    }

    private int size(Node x) {
        if (x == null) {
            return 0;
        }
        return 1 + size(x.izq) + size(x.der);
    }

    // Metodo publico para visualizar el arbol desde el Main
    public void imprimirArbol() {
        imprimirArbol(root, "", true);
    }

    // Metodo privado recursivo que dibuja la estructura grafica
    private void imprimirArbol(Node nodo, String prefijo, boolean esIzquierdo) {
        if (nodo != null) {
            System.out.println(prefijo + (esIzquierdo ? "├── " : "└── ") + nodo.key + " (H:" + nodo.altura + ")");
            imprimirArbol(nodo.izq, prefijo + (esIzquierdo ? "│   " : "    "), true);
            imprimirArbol(nodo.der, prefijo + (esIzquierdo ? "│   " : "    "), false);
        }
    }
}
