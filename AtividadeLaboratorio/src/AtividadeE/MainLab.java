package AtividadeE;

public class MainLab {

    static int dataLista[] = new int[100];
    static int sizeLista = 0;

    static void insertAtFront(int v) {
        for (int i = sizeLista; i > 0; i--) dataLista[i] = dataLista[i-1];
        dataLista[0] = v;
        sizeLista++;
    }

    static void insertAtBack(int v) {
        dataLista[sizeLista++] = v;
    }

    static void removeFromFront() {
        if (sizeLista == 0) return;
        for (int i = 0; i < sizeLista-1; i++) dataLista[i] = dataLista[i+1];
        sizeLista--;
    }

    static void removeFromBack() {
        if (sizeLista > 0) sizeLista--;
    }

    static void printLista() {
        for (int i = 0; i < sizeLista; i++) System.out.print(dataLista[i] + " ");
        System.out.println();
    }


    static int bst[] = new int[100];
    static int bstUsed = 0;

    static void bstInsert(int v) {
        bst[bstUsed++] = v;
    }

    static void inorderRec(int i) {
        if (i >= bstUsed) return;
        inorderRec(left(i));
        System.out.print(bst[i] + " ");
        inorderRec(right(i));
    }

    static void preorderRec(int i) {
        if (i >= bstUsed) return;
        System.out.print(bst[i] + " ");
        preorderRec(left(i));
        preorderRec(right(i));
    }

    static void postorderRec(int i) {
        if (i >= bstUsed) return;
        postorderRec(left(i));
        postorderRec(right(i));
        System.out.print(bst[i] + " ");
    }

    static int left(int i) { return 2*i + 1; }
    static int right(int i) { return 2*i + 2; }

    public static void main(String[] args) {
        tarefaE1();
        tarefaE2();
    }

    static void tarefaE1() {
    	System.out.println("Tarefa E1");
        insertAtFront(1);
        insertAtBack(2);
        insertAtBack(3);
        insertAtFront(4);
        insertAtBack(5);
        printLista();
        removeFromFront();
        printLista();
        removeFromBack();
        printLista();
    }

    static void tarefaE2() {
    	System.out.println("\n\nTarefa E2");
        int[] v = {8,3,10,1,6,14,4,7,13};
        for (int n : v) bstInsert(n);
        inorderRec(0);   System.out.println();
        preorderRec(0);  System.out.println();
        postorderRec(0); System.out.println();
    }
}
