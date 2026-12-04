public class Node {
    private Misto data;
    private Node next;
    public Node(Misto data) {
        this.data = data;
        this.next = null;
    }

    public Misto getData() {
        return data;
    }

    public void setData(Misto data) {
        this.data = data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "Node{" +
                "data=" + data +
                ", next=" + next +
                '}';
    }
}
