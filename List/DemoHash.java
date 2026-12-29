import java.util.HashMap;
import java.util.TreeMap;

public class DemoHash {
    public static void main(String[] args) {

        HashMap<Integer, String> h = new HashMap<>();

        h.put(1, "A");
        h.put(2, "D");
        h.put(3, "C");
        h.put(4, "B");
        System.out.println(h);

        TreeMap<Integer, String> t = new TreeMap<>(h);
        System.out.println(t);

    }
}