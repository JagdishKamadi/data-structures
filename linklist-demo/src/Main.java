public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 5, 6, 0, 1, -1};
        Node head = buildList(arr);
        printList(head);
        Node revere = reverse(head);
        printList(revere);
    }

    private static Node buildList(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return null;
        }
        Node head = new Node(arr[0]);
        Node current = head;
        int i = 1;
        while (i < n) {
            current.next = new Node(arr[i]);
            current = current.next;
            i++;
        }
        return head;
    }

    private static void printList(Node head) {
        if (head == null) {
            System.out.println("[ ]");
        }

        System.out.print("[");
        while (head.next != null) {
            System.out.print(head.value + ", ");
            head = head.next;
        }
        System.out.print(head.value + "]");
        System.out.println();
    }

    private static Node reverse(Node head) {
        if (head == null) {
            return null;
        }

        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}
