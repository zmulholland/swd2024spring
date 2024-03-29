public class MainTest {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Node hi = new Node("4");
        list.insert(hi, 0);
        list.insert(new Node("1"), 1);
        list.insert(new Node("8"), 0);
        list.insert(new Node("15"), 2);
        list.delete(0);
        list.insert(new Node("deez"), 1);
        list.delete(2);
        System.out.println(list.getList());
    }
}
