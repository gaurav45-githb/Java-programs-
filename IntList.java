import java.util.LinkedList;

public class IntList {
    public static void main(String[] args) {
        LinkedList<Integer> l = new LinkedList<>();

        //add elements
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);

        System.out.println(l);

        // add element at first
        l.addFirst(10);
        System.out.println(l);

        // add element at last
        l.addLast(20);
        System.out.println(l);

        // remove first element
        l.removeFirst();
        System.out.println(l);


        // remove last element
        l.removeLast();
        System.out.println(l);

        System.out.println("First Element : "+l.getFirst());
        System.out.println("Last Element : "+l.getLast());

        System.out.println("Size of Linked List : " + l.size());


    }
}
