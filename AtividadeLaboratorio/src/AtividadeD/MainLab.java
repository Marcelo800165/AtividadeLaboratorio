package AtividadeD;
import java.util.*;

public class MainLab {
    public static void main(String[] args) {
        tarefaD1();
        tarefaD2();
    }

    static void tarefaD1() {
    	System.out.println("Tarefa D1");
        Set<String> hs = new HashSet<>();
        hs.add("Java");
        hs.add("Python");
        hs.add("C++");
        hs.add("Java");
        System.out.println(hs);
        TreeSet<Integer> ts = new TreeSet<>(Arrays.asList(10, 5, 8, 1));
        System.out.println(ts);
        System.out.println(ts.headSet(8));
        System.out.println(ts.tailSet(8));
    }

    static void tarefaD2() {
    	System.out.println("\n\nTarefa D2");
        Map<String, Integer> map = new HashMap<>();
        map.put("Ana", 90);
        map.put("Carlos", 80);
        map.put("Bianca", 85);
        System.out.println(map.get("Ana"));
        System.out.println(map.keySet());
        System.out.println(map.size());
        TreeMap<String, Integer> tm = new TreeMap<>(map);
        System.out.println(tm);
    }
}
