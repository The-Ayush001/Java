public class basic {
    public static class Node{
        int data; // value
        Node next; // address of next node

        // constructure
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
//    display
    static void display(Node head){
        while (head != null){
            System.out.print(head.data+" ");
            head = head.next;
        }
    }
//    display using reaction
    static void displayRec(Node head){
        if(head == null){
            return;
        }
        System.out.print(head.data+" ");
        displayRec(head.next);
    }
//    finding the length of list
    static int length(Node head){
        int count = 0;
        while(head != null){
            count++;
            head = head.next;
        }
        return count;
    }
    static void main() {
        Node a = new Node(5);
        Node b = new Node(7);
        Node c = new Node(64);
        Node d = new Node(2);
        Node e = new Node(34);
        // 5 7 64 2 34
        a.next = b; // 5->7 64 2 34
        b.next = c; // 5->7->64 2 34
        c.next = d; // 5->7->64->2 34
        d.next = e; // 5->7->64->2->34

        display(a);
        System.out.println();
        displayRec(a);
        System.out.println();
        System.out.println("Length of list: "+length(a));

    }
}
