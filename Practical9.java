import java.util.*;

public class Practical9 {
    public static void main(String[] args) {

        // ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        System.out.println("ArrayList: " + list);

        // Vector
        Vector<Integer> v = new Vector<>();
        v.add(100);
        v.add(200);
        System.out.println("Vector: " + v);

        // Stack
        Stack<String> st = new Stack<>();
        st.push("A");
        st.push("B");
        System.out.println("Top: " + st.peek());
        System.out.println("Popped: " + st.pop());

        // Hashtable
        Hashtable<Integer, String> h = new Hashtable<>();
        h.put(1, "Lily");
        h.put(2, "Misty");
        System.out.println("Key 2: " + h.get(2));
        System.out.println("Has key 1? " + h.containsKey(1));
    }
}
