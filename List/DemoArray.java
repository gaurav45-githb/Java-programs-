import java.util.*;

public class DemoArray{
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add("A");
        a.add("B");
        a.add("C");
        a.add("D");
        System.out.println(a);

        a.remove("C");
        System.out.println(a);
    }
}