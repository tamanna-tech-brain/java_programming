package LinkedList;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class LinkedList{  //user defined data structure
    Node head;  //Null
    Node tail;  //Null
    int size;
    void addAtHead(int val) {
        Node temp = new Node(val);
        if(head==null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void addAtTail(int val){
        Node temp = new Node(val);
        if(tail==null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void deleteAtHead() {
        if(head == null) { System.out.println("listv is empty");
        return;
    }
        head= head.next;
        if(head==null) tail =null;
        size--;
    }
    void deleteAtTail(){
        if(tail == null) {
            System.out.println("empty");
            return;
        }
        if(head == tail) {
        head = tail = null;
        } else {
        Node temp = head;

        while(temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
        tail = temp;
    }

        size--;
    }
    void display(){
        if(head == null) return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public interface LinkedListDataStructure {
    public static void main(String[] args){
        LinkedList l1 = new LinkedList();
        l1.addAtTail(10); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(20); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(30); l1.display();
        System.out.println(l1.size);
        l1.addAtTail(40); l1.display();
        System.out.println(l1.size);
        l1.addAtHead(50); l1.display();
        System.out.println(l1.size);
        l1.addAtHead(60);l1.display();
        System.out.println(l1.size);
        l1.deleteAtHead();l1.display();
        System.out.println(l1.size);
        l1.deleteAtTail(); l1.display();
        System.out.println(l1.size);
    }
}
