package AtividadeA;
import java.util.*;

public class MainLab {
    public static void main(String[] args) {
        tarefaA1();
        tarefaA2();
    }

    static void tarefaA1() {
    	System.out.println("Tarefa A1");
        List<Integer> l = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        Collections.sort(l);
        System.out.println(l);
        System.out.println(Collections.binarySearch(l, 8));
        Collections.reverse(l);
        System.out.println(l);
        Collections.shuffle(l);
        System.out.println(l);
    }

    static void tarefaA2() {
    	System.out.println("\n\nTarefa A2");
        List<String> l1 = new ArrayList<>(Arrays.asList("Java", "Python", "C++"));
        List<String> l2 = new ArrayList<>(Arrays.asList("C#", "Java", "Go"));
        Collections.addAll(l1, "Kotlin", "Swift");
        System.out.println(l1);
        System.out.println(Collections.frequency(l1, "Java"));
        System.out.println(Collections.disjoint(l1, l2));
        List<Integer> nums = Arrays.asList(3, 7, 1, 9, 4);
        System.out.println(Collections.min(nums));
        System.out.println(Collections.max(nums));
    }
}