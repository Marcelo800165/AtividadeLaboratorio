package AtividadeB;

import java.util.Stack;

public class MainLab {
	public static void main(String[] args) {
		tarefaB1();
	    tarefaB2();
    }

	static void tarefaB1() {
		System.out.println("Tarefa B1");
	    System.out.println(verificar("((2+3)*(4-1))"));
	    System.out.println(verificar(")(2+3)("));
	    System.out.println(verificar("(1+(2*3)"));
	}
	
	static String verificar(String s) {
	    Stack<Character> st = new Stack<>();
	    for (char c : s.toCharArray()) {
	        if (c == '(') st.push(c);
	        else if (c == ')') {
	            if (st.isEmpty()) return "Desbalanceada";
	            st.pop();
	        }
	    }
	    return st.isEmpty() ? "Balanceada" : "Desbalanceada";
	}
	
	static void tarefaB2() {
		System.out.println("\n\nTarefa B2");
	    String w = "ALGORITMO";
	    Stack<Character> st = new Stack<>();
	    for (char c : w.toCharArray()) st.push(c);
	    StringBuilder sb = new StringBuilder();
	    while (!st.isEmpty()) sb.append(st.pop());
	    System.out.println(sb.toString());
	}
}
