public class Node {
    private final Integer data;
    public Node left;
    public Node right;


    public Node(Integer data) {
        this.data = data;
        left = right = null;
    }

    public Integer getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Node{" +
                "data=" + data +
                ", left=" + left +
                ", right=" + right +
                '}';
    }
}