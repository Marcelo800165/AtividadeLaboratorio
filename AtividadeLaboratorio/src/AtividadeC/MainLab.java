package AtividadeC;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class MainLab {
	public static void main(String[] args) {
	    tarefaC1();
	    tarefaC2();
    }

	static void tarefaC1() {
		System.out.println("Tarefa C1");
	    Queue<String> q = new LinkedList<>();
	    q.offer("Doc1");
	    System.out.println(q);
	    q.offer("Doc2");
	    System.out.println(q);
	    q.offer("Doc3");
	    System.out.println(q);
	    q.poll();
	    System.out.println(q);
	    q.poll();
	    System.out.println(q);
	    q.offer("Doc4");
	    System.out.println(q);
	}
	
	static void tarefaC2() {
		System.out.println("\n\nTarefa C2");
	    PriorityQueue<Integer> pq = new PriorityQueue<>();
	    pq.offer(30);
	    pq.offer(10);
	    pq.offer(20);
	    pq.offer(40);
	    System.out.println(pq.peek());
	    while (!pq.isEmpty()) System.out.println(pq.poll());
	}
}
