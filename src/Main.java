/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author pingvii
 */
public class Main {

    public static void main(String[] args) {
        AVLST<String, Integer> avl = new AVLST<>();

        System.out.println("==================================================");
        System.out.println("        PRUEBA DE ÁRBOL BINARIO BALANCEADO (AVL)  ");
        System.out.println("==================================================\n");

        // -----------------------------------------------------------------
        // CASO 1: Rotacion Simple a la Izquierda (Derecha - Derecha)
        // -----------------------------------------------------------------
        System.out.println(">>> 1. Probando Rotacion Simple a la Izquierda...");
        System.out.println("Insertando 'A' y 'B'...");
        avl.put("A", 10);
        avl.put("B", 20);
        System.out.println("Insertando 'C' (Deberia desbalancear la raiz 'A'):");
        avl.put("C", 30);

        // Imprimir para ver como 'B' sube a la raiz
        avl.imprimirArbol();
        System.out.println("--------------------------------------------------\n");

        // -----------------------------------------------------------------
        // CASO 2: Rotacion Simple a la Derecha (Izquierda - Izquierda)
        // -----------------------------------------------------------------
        // Para provocarlo de forma limpia, vaciamos el arbol e insertamos en orden inverso
        System.out.println(">>> 2. Probando Rotación Simple a la Derecha...");
        avl = new AVLST<>(); // Reiniciamos el árbol
        System.out.println("Insertando 'C' y 'B'...");
        avl.put("C", 30);
        avl.put("B", 20);
        System.out.println("Insertando 'A' (Deberia desbalancear la raiz 'C'):");
        avl.put("A", 10);

        // Imprimir para ver como 'B' vuelve a ser la raiz
        avl.imprimirArbol();
        System.out.println("--------------------------------------------------\n");

        // -----------------------------------------------------------------
        // CASO 3: Rotacion Doble Izquierda-Derecha (Interna a Izquierda)
        // -----------------------------------------------------------------
        System.out.println(">>> 3. Probando Rotacion Doble Izquierda-Derecha...");
        avl = new AVLST<>(); // Reiniciamos
        System.out.println("Insertando 'C' y 'A'...");
        avl.put("C", 30);
        avl.put("A", 10);
        System.out.println("Insertando 'B' (Forma un zigzag: hijo izquierdo, nieto derecho):");
        avl.put("B", 20);

        // Imprimir para ver como se endereza y 'B' toma el control
        avl.imprimirArbol();
        System.out.println("--------------------------------------------------\n");

        // -----------------------------------------------------------------
        // CASO 4: Rotacion Doble Derecha-Izquierda (Interna a Derecha)
        // -----------------------------------------------------------------
        System.out.println(">>> 4. Probando Rotacion Doble Derecha-Izquierda...");
        avl = new AVLST<>(); // Reiniciamos
        System.out.println("Insertando 'A' y 'C'...");
        avl.put("A", 10);
        avl.put("C", 30);
        System.out.println("Insertando 'B' (Zigzag inverso: hijo derecho, nieto izquierdo):");
        avl.put("B", 20);

        // Imprimir resultado
        avl.imprimirArbol();
        System.out.println("--------------------------------------------------\n");

        // -----------------------------------------------------------------
        // PRUEBA FINAL: Crecimiento y Metodos de la Tabla de Simbolos
        // -----------------------------------------------------------------
        System.out.println(">>> 5. Prueba Final de Integracion y Metodos API...");
        System.out.println("Insertando mas elementos ('D', 'E', 'F')...");
        avl.put("D", 40);
        avl.put("E", 50);
        avl.put("F", 60);

        System.out.println("\nEstructura final completa del Arbol AVL:");
        avl.imprimirArbol();

        System.out.println("\nVerificando el estado de la Tabla de Símbolos:");
        System.out.println("¿El arbol esta vacio?: " + avl.isEmpty());
        System.out.println("Cantidad total de nodos (size): " + avl.size());
        System.out.println("¿Contiene la clave 'D'?: " + avl.contains("D"));
        System.out.println("Obteniendo el valor de la clave 'D': " + avl.get("D"));

        System.out.println("\nActualizando el valor de la clave 'B' de 20 a 999...");
        avl.put("B", 999);
        System.out.println("Nuevo valor de 'B': " + avl.get("B"));
        System.out.println("==================================================");
    }
}
