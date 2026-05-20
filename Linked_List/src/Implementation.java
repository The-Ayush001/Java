public class Implementation {
    public static class Node{
        int data;
        Node next;

//        constructure
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static class linkedlist{
        Node head = null;
        Node tell = null;
        void insertAtEnd(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }
            else{
                tell.next = temp;
            }
            tell = temp;
        }
        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }
    }
    static void main() {

        linkedlist ll = new linkedlist();
        ll.insertAtEnd(8);
        ll.insertAtEnd(5);
        ll.insertAtEnd(2);
        ll.display();
    }
}
